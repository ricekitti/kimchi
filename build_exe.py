"""Package the Rice command injector as a 7-Zip self-extracting EXE."""
from pathlib import Path
import argparse
import hashlib
import os
import shutil
import subprocess
import sys
import tempfile
import time

try:
    import py7zr
except ImportError as exc:
    raise SystemExit("Install build dependency: python -m pip install -r requirements-exe.txt") from exc

ROOT = Path(__file__).resolve().parent
ASSETS = ROOT / "assets" / "launcher"
DIST = ROOT / "dist"
SFX = ASSETS / "7z-sfx.bin"
CONFIG = ASSETS / "config.txt"
COMMAND = ASSETS / "Rice.cmd"
JAR = DIST / "snowy.jar"
EXE = DIST / "Rice-cli.exe"
EXPECTED = {
    SFX: "5bacfdac1fecc61131e210c904e080a32f36f3fe730ada57cf9daeab86acb14c",
    CONFIG: "20a40fb56162ae12a3c5496d84b6a2fb04fd3dc2b20f7c0012cb774e9d26f60d",
    COMMAND: "e872dd7df7e0a72f895478626f5c83c2dca60c85ce5936f508ec2631b8b20703",
}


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
    for path, expected in EXPECTED.items():
        if digest(path) != expected:
            raise SystemExit(f"Launcher asset differs from the supplied executable: {path}")

    env = os.environ.copy()
    env.pop("JAVA_TOOL_OPTIONS", None)
    subprocess.run([sys.executable, str(ROOT / "build.py")], check=True, cwd=ROOT, env=env)

    DIST.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix="snowy-exe-", dir=DIST) as temp:
        archive = Path(temp) / "payload.7z"
        with py7zr.SevenZipFile(archive, "w", filters=[{"id": py7zr.FILTER_LZMA2, "preset": 7}]) as seven:
            seven.write(JAR, "snowy.jar")
            seven.write(COMMAND, "Rice.cmd")
        with py7zr.SevenZipFile(archive) as seven:
            if set(seven.getnames()) != {"snowy.jar", "Rice.cmd"}:
                raise SystemExit("Unexpected files in the 7-Zip payload")

        staged = Path(temp) / output_exe.name
        with staged.open("wb") as target:
            for component in (SFX, CONFIG, archive):
                with component.open("rb") as source:
                    shutil.copyfileobj(source, target)
        with staged.open("rb") as source:
            if source.read(2) != b"MZ":
                raise SystemExit("Rebuilt file has no PE header")
        for attempt in range(8):
            try:
                os.replace(staged, output_exe)
                break
            except PermissionError:
                if attempt == 7:
                    raise
                time.sleep(0.25 * (attempt + 1))

    print(f"Built {output_exe} ({output_exe.stat().st_size:,} bytes, SHA-256 {digest(output_exe)})")
    print("The SFX module opens the Rice command script, which runs the rebuilt Java payload.")


if __name__ == "__main__":
    main()
