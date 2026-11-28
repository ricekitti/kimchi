"""Build a native Rice console EXE with a raw embedded Java agent (no archive)."""
from pathlib import Path
import argparse
import hashlib
import os
import shutil
import struct
import subprocess
import sys
import tempfile
import time

ROOT = Path(__file__).resolve().parent
DIST = ROOT / "dist"
SOURCE = ROOT / "src" / "native" / "rice_launcher.c"
JAR = DIST / "snowy.jar"
EXE = DIST / "Rice-openadjust.exe"
MAGIC = b"RICEJAR1"


def digest(path: Path) -> str:
    sha = hashlib.sha256()
    with path.open("rb") as source:
        for block in iter(lambda: source.read(1024 * 1024), b""):
            sha.update(block)
    return sha.hexdigest()


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--output", type=Path, default=EXE, help="Destination EXE path")
    output_exe = parser.parse_args().output.resolve()
    output_exe.parent.mkdir(parents=True, exist_ok=True)

    compiler = shutil.which("gcc")
    if compiler is None:
        raise SystemExit("A Windows x64 MinGW-w64 gcc compiler is required to build the native launcher.")

    env = os.environ.copy()
    env.pop("JAVA_TOOL_OPTIONS", None)
    subprocess.run([sys.executable, str(ROOT / "build.py")], check=True, cwd=ROOT, env=env)

    with tempfile.TemporaryDirectory(prefix="rice-native-", dir=DIST) as temp:
        work = Path(temp)
        stub = work / "rice-stub.exe"
        staged = work / output_exe.name
        subprocess.run(
            [compiler, "-std=c11", "-O2", "-Wall", "-Wextra", "-municode", "-static", "-s", str(SOURCE), "-ladvapi32", "-o", str(stub)],
            check=True,
            cwd=ROOT,
            env=env,
        )

        jar_hash = bytes.fromhex(digest(JAR))
        jar_size = JAR.stat().st_size
        with staged.open("wb") as target:
            with stub.open("rb") as source:
                shutil.copyfileobj(source, target)
            with JAR.open("rb") as source:
                shutil.copyfileobj(source, target)
            target.write(jar_hash)
            target.write(struct.pack("<Q", jar_size))
            target.write(MAGIC)

        with staged.open("rb") as source:
            if source.read(2) != b"MZ":
                raise SystemExit("Native launcher has no PE header")
            source.seek(-48, os.SEEK_END)
            if source.read(32) != jar_hash or struct.unpack("<Q", source.read(8))[0] != jar_size or source.read(8) != MAGIC:
                raise SystemExit("Embedded JAR footer verification failed")
        for attempt in range(8):
            try:
                os.replace(staged, output_exe)
                break
            except PermissionError:
                if attempt == 7:
                    raise
                time.sleep(0.25 * (attempt + 1))

    print(f"Built {output_exe} ({output_exe.stat().st_size:,} bytes, SHA-256 {digest(output_exe)})")
    print("Native console launcher with embedded JAR; no 7-Zip or external extraction tool.")


if __name__ == "__main__":
    main()
