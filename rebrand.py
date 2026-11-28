"""Apply the Kimchi branding map to the four recovered game variant JARs.

The complete decompiled variants cannot be compiled as a unit. The map pairs
the original obfuscated string constants with their Kimchi equivalents and
updates only UTF-8 constant-pool entries in existing class files.
"""
from __future__ import annotations

import json
import os
from pathlib import Path
import struct
import time
import zipfile

ROOT = Path(__file__).resolve().parent
MAP = json.loads((ROOT / "branding-map.json").read_text(encoding="utf-8"))
FLAVORS = ROOT / "src" / "loader" / "flavors"


def patch_class(data: bytes, replacements: dict[str, str]) -> tuple[bytes, int]:
    if data[:4] != b"\xca\xfe\xba\xbe":
        raise ValueError("Invalid Java class")
    count = struct.unpack_from(">H", data, 8)[0]
    offset = 10
    output = bytearray(data[:offset])
    changed = 0
    index = 1
    while index < count:
        tag = data[offset]
        output.append(tag)
        offset += 1
        if tag == 1:
            length = struct.unpack_from(">H", data, offset)[0]
            raw = data[offset + 2:offset + 2 + length]
            old = raw.decode("utf-8")
            new = replacements.get(old, old)
            encoded = new.encode("utf-8")
            output.extend(struct.pack(">H", len(encoded)))
            output.extend(encoded)
            changed += new != old
            offset += 2 + length
        else:
            size = {3: 4, 4: 4, 5: 8, 6: 8, 7: 2, 8: 2,
                    9: 4, 10: 4, 11: 4, 12: 4, 15: 3, 16: 2,
                    17: 4, 18: 4, 19: 2, 20: 2}.get(tag)
            if size is None:
                raise ValueError(f"Unknown constant pool tag {tag}")
            output.extend(data[offset:offset + size])
            offset += size
            if tag in (5, 6):
                index += 1
        index += 1
    output.extend(data[offset:])
    return bytes(output), changed


def patch_jar(variant: str, replacements: dict[str, str]) -> None:
    jar = FLAVORS / f"snowy-{variant}.jar"
    temporary = jar.with_suffix(".branding.tmp")
    total = 0
    try:
        with zipfile.ZipFile(jar) as source, zipfile.ZipFile(temporary, "w") as target:
            for entry in source.infolist():
                data = source.read(entry.filename)
                if entry.filename.endswith(".class"):
                    data, changed = patch_class(data, replacements)
                    total += changed
                target.writestr(entry, data)
        with zipfile.ZipFile(temporary) as check:
            if check.testzip() is not None:
                raise ValueError(f"Corrupt variant JAR: {variant}")
        for attempt in range(5):
            try:
                os.replace(temporary, jar)
                break
            except PermissionError:
                if attempt == 4:
                    raise
                time.sleep(0.2 * (attempt + 1))
    finally:
        temporary.unlink(missing_ok=True)
    print(f"Kimchi branding: {variant}: {total} class constants updated")


def main() -> None:
    for variant, replacements in MAP.items():
        patch_jar(variant, replacements)


if __name__ == "__main__":
    main()
