"""Compile the four recovered DropdownGui classes and rebuild the loader JAR.

Requires the Minecraft 1.8.9 client and MCP/SRG development JARs. The latter
can be supplied explicitly or found in the local essential-loom Gradle cache.
"""
from __future__ import annotations

import argparse
import base64
import hashlib
import os
from pathlib import Path
import re
import subprocess
import sys
import tempfile
import time
from urllib.request import urlopen
import zipfile

ROOT = Path(__file__).resolve().parent
TOOLS = ROOT / "tools"
FLAVORS = ROOT / "src" / "loader" / "flavors"
SOURCES = ROOT / "src" / "flavors"
ASM = {
    "asm-9.7.1.jar": (
        "https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar",
        "8cadd43ac5eb6d09de05faecca38b917a040bb9139c7edeb4cc81c740b713281",
    ),
    "asm-commons-9.7.1.jar": (
        "https://repo.maven.apache.org/maven2/org/ow2/asm/asm-commons/9.7.1/asm-commons-9.7.1.jar",
        "9a579b54d292ad9be171d4313fd4739c635592c2b5ac3a459bbd1049cddec6a0",
    ),
    "calamus-1.8.9-v2.jar": (
        "https://maven.ornithemc.net/releases/net/ornithemc/calamus-intermediary-gen2/1.8.9/calamus-intermediary-gen2-1.8.9-v2.jar",
        "45552a6227c40bbd172c2b33c2130365c0c155baaef906a19e4ad313fdc88a25",
    ),
}


def run(*args: str) -> None:
    env = os.environ.copy()
    env.pop("JAVA_TOOL_OPTIONS", None)
    subprocess.run(args, check=True, cwd=ROOT, env=env)


def dependency(name: str) -> Path:
    url, digest = ASM[name]
    path = TOOLS / name
    if not path.exists():
        print("Downloading", name)
        data = urlopen(url, timeout=30).read()
        if hashlib.sha256(data).hexdigest() != digest:
            raise RuntimeError("Checksum mismatch: " + name)
        path.write_bytes(data)
    if hashlib.sha256(path.read_bytes()).hexdigest() != digest:
        raise RuntimeError("Checksum mismatch: " + str(path))
    return path


def find_mapped(name: str) -> Path:
    root = Path.home() / ".gradle" / "caches" / "essential-loom" / "1.8.9"
    hits = list(root.rglob(name))
    if not hits:
        raise FileNotFoundError(f"{name} not found; pass its path with --{name.split('-')[1]}-jar")
    return hits[0]


def compile_ui(variant: str, game: Path, libraries: list[Path], workspace: Path, flavor: Path) -> Path:
    output = workspace / ("classes-" + variant)
    output.mkdir()
    extra = []
    if variant in ("mcp", "srg"):
        stub = workspace / "stubs/net/minecraftforge/common/capabilities/ICapabilitySerializable.java"
        stub.parent.mkdir(parents=True, exist_ok=True)
        stub.write_text("package net.minecraftforge.common.capabilities; public interface ICapabilitySerializable<T> {}\n", encoding="utf-8")
        stub_classes = workspace / (variant + "-stub-classes")
        stub_classes.mkdir()
        run("javac", "-d", str(stub_classes), str(stub))
        extra.append(stub_classes)
    classpath = os.pathsep.join(str(p) for p in [flavor, game, *extra, *libraries])
    source = SOURCES / variant / "com" / "snowy" / "gui" / "DropdownGui.java"
    hud = SOURCES / variant / "com" / "snowy" / "gui" / "ModuleHud.java"
    click_gui = SOURCES / variant / "com" / "snowy" / "gui" / "ClickGui.java"
    modern_gui = SOURCES / variant / "com" / "snowy" / "gui" / "ModernGui.java"
    tab = SOURCES / variant / "com" / "snowy" / "gui" / "Tab.java"
    bind_menu = SOURCES / variant / "com" / "snowy" / "gui" / "ModuleBindMenu.java"
    confirm_delete = SOURCES / variant / "com" / "snowy" / "gui" / "ConfirmConfigDelete.java"
    confirm_change = SOURCES / variant / "com" / "snowy" / "gui" / "ConfirmConfigChange.java"
    config_prompts = SOURCES / variant / "com" / "snowy" / "gui" / "ConfigPrompts.java"
    profiles = SOURCES / variant / "com" / "snowy" / "config" / "Profiles.java"
    command = SOURCES / variant / "com" / "snowy" / "gui" / "CommandSnowy.java"
    bed_name = {"notch": "t", "mcp": "Recovered_1l", "srg": "s", "ornithe": "s"}[variant]
    bed = SOURCES / variant / "com" / "snowy" / "z" / (bed_name + ".java")
    anticheat_name = {"notch": "Recovered_0", "mcp": "Recovered_27", "srg": "Recovered_1", "ornithe": "Recovered_1"}[variant]
    anticheat = SOURCES / variant / "com" / "snowy" / "z" / (anticheat_name + ".java")
    timer_name = {"mcp": "z", "srg": "Recovered_3b", "ornithe": "Recovered_3c", "notch": "Recovered_3c"}[variant]
    timer = SOURCES / variant / "com" / "snowy" / "z" / (timer_name + ".java")
    binds = SOURCES / variant / "com" / "snowy" / "Binds.java"
    licensing = SOURCES / variant / "com" / "snowy" / "auth" / "Licensing.java"
    presence = SOURCES / variant / "com" / "snowy" / "auth" / "Presence.java"
    args = workspace / (variant + "-javac.txt")
    args.write_text(
        "--release\n8\n-Xlint:-options\n-encoding\nUTF-8\n-sourcepath\n\"\"\n-cp\n\""
        + classpath.replace("\\", "/") + "\"\n-d\n\"" + output.as_posix()
        + "\"\n\"" + source.as_posix() + "\"\n\"" + hud.as_posix()
        + "\"\n\"" + click_gui.as_posix() + "\"\n\"" + modern_gui.as_posix() + "\"\n\"" + tab.as_posix()
        + "\"\n\"" + bind_menu.as_posix() + "\"\n\"" + confirm_delete.as_posix() + "\"\n\"" + confirm_change.as_posix()
        + "\"\n\"" + profiles.as_posix() + "\"\n\"" + config_prompts.as_posix()
        + "\"\n\"" + command.as_posix() + "\"\n\"" + bed.as_posix()
        + "\"\n\"" + anticheat.as_posix()
        + "\"\n\"" + timer.as_posix()
        + "\"\n\"" + binds.as_posix()
        + "\"\n\"" + licensing.as_posix()
        + "\"\n\"" + presence.as_posix() + "\"\n", encoding="utf-8"
    )
    run("javac", "@" + str(args))
    compiled = list(output.rglob("DropdownGui*.class"))
    if len(compiled) < 1:
        raise RuntimeError(f"No {variant} dropdown class files were compiled")
    archive = workspace / (variant + "-compiled.jar")
    with zipfile.ZipFile(archive, "w") as jar:
        for item in output.rglob("*.class"):
            jar.write(item, item.relative_to(output).as_posix())
    return archive


def rice_chat_prefix(data: bytes, variant: str) -> bytes:
    source = (SOURCES / variant / "com/snowy/util/Conditions.java").read_text(encoding="utf-8")
    replacements: dict[bytes, bytes] = {}
    targets: set[bytes] = set()
    for encrypted, raw_seed in re.findall(r'S\.d\("([^"]+)",\s*(-?\d+)\)', source):
        seed = int(raw_seed)
        raw = base64.b64decode(encrypted)
        chars = []
        for index in range(len(raw) // 2):
            mixed = (seed - index * 1640531527) & 0xFFFFFFFF
            mixed ^= mixed >> 15
            mixed = (mixed * 739982445) & 0xFFFFFFFF
            mixed ^= mixed >> 13
            chars.append(chr(((raw[2 * index] << 8) | raw[2 * index + 1]) ^ (mixed & 65535)))
        decoded = "".join(chars)
        if "\u2744" not in decoded:
            continue
        def encode(value: str) -> bytes:
            encoded_bytes = bytearray()
            for index, character in enumerate(value):
                mixed = (seed - index * 1640531527) & 0xFFFFFFFF
                mixed ^= mixed >> 15
                mixed = (mixed * 739982445) & 0xFFFFFFFF
                mixed ^= mixed >> 13
                encoded_bytes.extend((ord(character) ^ (mixed & 65535)).to_bytes(2, "big"))
            return base64.b64encode(encoded_bytes)

        target = encode(decoded.replace("\u00a7b\u2744", "\u00a76\u00a7lR\u00a7e\u00a7li\u00a7f\u00a7lc\u00a7e\u00a7le"))
        replacements[encrypted.encode("ascii")] = target
        replacements[encode(decoded.replace("\u2744", "\u2668"))] = target
        targets.add(target)
    if len(targets) < 2:
        raise RuntimeError(f"Rice chat prefix source constants missing in {variant}")

    found: set[bytes] = set()
    count = int.from_bytes(data[8:10], "big")
    offset, index = 10, 1
    output = bytearray(data[:10])
    sizes = {3: 4, 4: 4, 5: 8, 6: 8, 7: 2, 8: 2, 9: 4, 10: 4,
             11: 4, 12: 4, 15: 3, 16: 2, 17: 4, 18: 4, 19: 2, 20: 2}
    while index < count:
        tag = data[offset]
        output.append(tag)
        offset += 1
        if tag == 1:
            length = int.from_bytes(data[offset:offset + 2], "big")
            value = data[offset + 2:offset + 2 + length]
            replaced = replacements.get(value, value)
            if replaced in targets:
                found.add(replaced)
            output.extend(len(replaced).to_bytes(2, "big"))
            output.extend(replaced)
            offset += 2 + length
        else:
            size = sizes[tag]
            output.extend(data[offset:offset + size])
            offset += size
            if tag in (5, 6):
                index += 1
        index += 1
    output.extend(data[offset:])
    if len(found) < 2:
        raise RuntimeError(f"Rice chat prefix constants missing in {variant} Conditions class")
    return bytes(output)


def patch_jar(variant: str, compiled: Path) -> None:
    target = FLAVORS / ("snowy-" + variant + ".jar")
    with zipfile.ZipFile(compiled) as jar:
        changed = {name: jar.read(name) for name in jar.namelist()}
    font_root = ROOT / "src" / "assets" / "adjust" / "font"
    for font_name in ("Tahoma.ttf", "TahomaBD.otf", "AdjustIcons.ttf"):
        changed["assets/rice/font/" + font_name] = (font_root / font_name).read_bytes()
    config_root = ROOT / "src" / "assets" / "rice" / "configs"
    for config_name in ("hvh", "closet"):
        changed["assets/rice/configs/" + config_name + ".cfg"] = (config_root / (config_name + ".cfg")).read_bytes()
    temp = target.with_suffix(".ui-build.tmp")
    try:
        with zipfile.ZipFile(target) as original, zipfile.ZipFile(temp, "w") as output:
            for entry in original.infolist():
                if entry.filename.startswith("com/snowy/gui/DropdownGui$") and entry.filename not in changed:
                    continue
                if entry.filename.startswith("com/snowy/gui/AllHudEditor"):
                    continue
                data = changed.pop(entry.filename, original.read(entry.filename))
                if entry.filename == "com/snowy/util/Conditions.class":
                    data = rice_chat_prefix(data, variant)
                output.writestr(entry, data)
            for name, data in changed.items():
                output.writestr(name, data)
        with zipfile.ZipFile(temp) as check:
            if check.testzip() is not None:
                raise RuntimeError(f"Corrupt rebuilt JAR: {temp}")
            if b" to search..." not in check.read("com/snowy/gui/DropdownGui.class"):
                raise RuntimeError(f"Search UI missing in {temp}")
            for font_name in ("Tahoma.ttf", "TahomaBD.otf", "AdjustIcons.ttf"):
                if check.read("assets/rice/font/" + font_name) != (font_root / font_name).read_bytes():
                    raise RuntimeError(f"Font asset mismatch in {temp}: {font_name}")
        for attempt in range(8):
            try:
                os.replace(temp, target)
                break
            except PermissionError:
                if attempt == 7:
                    raise
                time.sleep(0.25 * (attempt + 1))
    finally:
        if temp.exists():
            temp.unlink()
    print("Updated", target)


def main() -> None:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--game-jar", type=Path, default=Path.home() / "AppData/Roaming/.minecraft/versions/1.8.9/1.8.9.jar")
    parser.add_argument("--mcp-jar", type=Path)
    parser.add_argument("--srg-jar", type=Path)
    parser.add_argument("--libraries", type=Path, default=Path.home() / "AppData/Roaming/.minecraft/libraries")
    args = parser.parse_args()
    game = args.game_jar.resolve()
    mcp = (args.mcp_jar or find_mapped("minecraft-mapped.jar")).resolve()
    srg = (args.srg_jar or find_mapped("minecraft-srg.jar")).resolve()
    for p in (game, mcp, srg, args.libraries):
        if not p.exists():
            raise FileNotFoundError(p)
    libraries = [p for p in args.libraries.rglob("*.jar") if "natives-" not in p.name]
    asm = dependency("asm-9.7.1.jar")
    commons = dependency("asm-commons-9.7.1.jar")
    calamus = dependency("calamus-1.8.9-v2.jar")
    helper_classpath = os.pathsep.join(map(str, (asm, commons)))
    (ROOT / "build").mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix="ui-build-", dir=ROOT / "build") as tmp:
        workspace = Path(tmp)
        run("javac", "-cp", helper_classpath, "-d", str(workspace),
            str(TOOLS / "RelocateDefaultClasses.java"), str(TOOLS / "RemapTiny.java"),
            str(TOOLS / "StripOrnitheCompileStub.java"), str(TOOLS / "RenameClasses.java"),
            str(TOOLS / "RestoreRecoveredClasses.java"))
        helper = os.pathsep.join((str(workspace), helper_classpath))
        notch_game = workspace / "notch-game.jar"
        notch_flavor = workspace / "notch-flavor.jar"
        ornate_game = workspace / "ornithe-game.jar"
        run("java", "-cp", helper, "RelocateDefaultClasses", str(game), str(game), str(notch_game))
        run("java", "-cp", helper, "RelocateDefaultClasses", str(game), str(FLAVORS / "snowy-notch.jar"), str(notch_flavor))
        run("java", "-cp", helper, "RemapTiny", str(game), str(calamus), str(ornate_game))
        # The Notch source imports temporarily relocated default-package types.
        original_notch = FLAVORS / "snowy-notch.jar"
        temp_notch = workspace / "notch-original.jar"
        moved_notch = False
        try:
            os.replace(original_notch, temp_notch)
            moved_notch = True
            os.replace(notch_flavor, original_notch)
            compiled = {}
            for variant, mapped_game in (("mcp", mcp), ("notch", notch_game), ("ornithe", ornate_game), ("srg", srg)):
                original_flavor = FLAVORS / ("snowy-" + variant + ".jar")
                renamed_flavor = workspace / (variant + "-renamed.jar")
                run("java", "-cp", helper, "RenameClasses", str(original_flavor), str(renamed_flavor))
                compiled[variant] = compile_ui(variant, mapped_game, libraries, workspace, renamed_flavor)
        finally:
            if moved_notch:
                if original_notch.exists():
                    original_notch.unlink()
                os.replace(temp_notch, original_notch)
        restored_notch = workspace / "notch-restored.jar"
        run("java", "-cp", helper, "RelocateDefaultClasses", str(game), str(compiled["notch"]), str(restored_notch), "reverse")
        compiled["notch"] = restored_notch
        stripped_ornithe = workspace / "ornithe-stripped.jar"
        run("java", "-cp", helper, "StripOrnitheCompileStub", str(compiled["ornithe"]), str(stripped_ornithe))
        compiled["ornithe"] = stripped_ornithe
        for variant, archive in list(compiled.items()):
            restored = workspace / (variant + "-numeric.jar")
            run("java", "-cp", helper, "RestoreRecoveredClasses", str(FLAVORS / ("snowy-" + variant + ".jar")), str(archive), str(restored))
            compiled[variant] = restored
        for variant, archive in compiled.items():
            patch_jar(variant, archive)
    run(sys.executable, str(ROOT / "rebrand.py"))
    run(sys.executable, str(ROOT / "build.py"))


if __name__ == "__main__":
    main()
