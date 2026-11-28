"""Repackage the rebuilt Snowy JAR as the original 7-Zip self-extracting EXE."""
from pathlib import Path
import argparse
import hashlib
import os
import shutil
import subprocess
import sys
import tempfile

try:
    import py7zr
except ImportError as exc:
    raise SystemExit("Install build dependency: python -m pip install -r requirements-exe.txt") from exc

ROOT = Path(__file__).resolve().parent
ASSETS = ROOT / "assets" / "launcher"
DIST = ROOT / "dist"
SFX = ASSETS / "7z-sfx.bin"
CONFIG = ASSETS / "config.txt"
BOOTSTRAP = ASSETS / "snowy_inject.exe"
JAR = DIST / "snowy.jar"
EXE = DIST / "Kimchi-dev-v2.exe"
EXPECTED = {
    SFX: "5bacfdac1fecc61131e210c904e080a32f36f3fe730ada57cf9daeab86acb14c",
    CONFIG: "2bd168bb4982c6dfab8c4e01642a3aa456c196b655d20c862b877b58b086ee78",
    BOOTSTRAP: "9639fc7c66ba054dc35e0b5b243059826cc44467c28fa831c4b6dd82cf914b85",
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
            seven.write(BOOTSTRAP, "snowy_inject.exe")
        with py7zr.SevenZipFile(archive) as seven:
            if set(seven.getnames()) != {"snowy.jar", "snowy_inject.exe"}:
                raise SystemExit("Unexpected files in the 7-Zip payload")

        staged = Path(temp) / output_exe.name
        with staged.open("wb") as target:
            for component in (SFX, CONFIG, archive):
                with component.open("rb") as source:
                    shutil.copyfileobj(source, target)
        with staged.open("rb") as source:
            if source.read(2) != b"MZ":
                raise SystemExit("Rebuilt file has no PE header")
        os.replace(staged, output_exe)

    print(f"Built {output_exe} ({output_exe.stat().st_size:,} bytes, SHA-256 {digest(output_exe)})")
    print("The SFX module and small native launcher are preserved binary components; the Java payload is rebuilt.")


if __name__ == "__main__":
    main()
