"""Rebuild the recovered Snowy Java loader without executing the original EXE."""
from pathlib import Path
import os
import shutil
import subprocess
import tempfile
import time
import zipfile

ROOT = Path(__file__).resolve().parent
SOURCE = ROOT / "src" / "loader"
OUTPUT = ROOT / "dist" / "snowy.jar"
STUB = "package net.minecraft.client; public class Minecraft { public java.io.File mcDataDir; public static Minecraft getMinecraft() { return null; } }\n"


def run(*args):
    env = os.environ.copy()
    env.pop("JAVA_TOOL_OPTIONS", None)
    subprocess.run(args, check=True, env=env)


def main():
    sources = sorted((SOURCE / "com").rglob("*.java"))
    if not sources:
        raise SystemExit("No loader source files found")
    OUTPUT.parent.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix="snowy-build-") as tmp:
        work = Path(tmp)
        stub_source = work / "stub" / "net" / "minecraft" / "client" / "Minecraft.java"
        stub_source.parent.mkdir(parents=True)
        stub_source.write_text(STUB, encoding="utf-8")
        stubs = work / "stubs"
        stubs.mkdir()
        run("javac", "--release", "8", "-Xlint:-options", "-d", str(stubs), str(stub_source))
        classes = work / "classes"
        classes.mkdir()
        arguments = work / "sources.txt"
        arguments.write_text("".join('"' + p.as_posix() + '"\n' for p in sources), encoding="utf-8")
        run("javac", "--release", "8", "-Xlint:-options", "-encoding", "UTF-8", "-cp", str(stubs), "-d", str(classes), "@" + str(arguments))
        manifest = (SOURCE / "META-INF" / "MANIFEST.MF").read_bytes().replace(b"\r\r\n", b"\r\n")
        staged = work / "snowy.jar"
        with zipfile.ZipFile(staged, "w", zipfile.ZIP_DEFLATED, compresslevel=6) as jar:
            jar.writestr("META-INF/MANIFEST.MF", manifest)
            for p in classes.rglob("*.class"):
                jar.write(p, p.relative_to(classes).as_posix())
            for p in SOURCE.rglob("*"):
                if p.is_file() and p.suffix != ".java" and p.relative_to(SOURCE).as_posix() != "META-INF/MANIFEST.MF":
                    jar.write(p, p.relative_to(SOURCE).as_posix())
        for attempt in range(5):
            try:
                os.replace(staged, OUTPUT)
                break
            except PermissionError:
                if attempt == 4:
                    raise
                time.sleep(0.2 * (attempt + 1))
    print(OUTPUT)
    print("Note: game variants are packaged from src/loader/flavors. Run build_ui.py after editing game UI or dev licensing source.")


if __name__ == "__main__":
    main()
