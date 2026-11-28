"""Rename encoded user-facing Kimchi strings in recovered sources and bundled JARs.

The old Snowy cipher strings remain map keys so rebuilding an original variant
still produces Rice. The current Kimchi strings are keys too, for incremental
builds whose variant JARs have already been rebranded.
"""
from __future__ import annotations

import base64
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SOURCE = ROOT / "src" / "flavors"
MAP_FILE = ROOT / "branding-map.json"
CALL = re.compile(r'S\.d\(\s*"([A-Za-z0-9+/=]+)"\s*,\s*(-?\d+)\s*\)', re.S)


def mix(seed: int, index: int) -> int:
    value = (seed + index * -1640531527) & 0xFFFFFFFF
    value ^= value >> 15
    value = value * 739982445 & 0xFFFFFFFF
    value ^= value >> 13
    return value & 0xFFFF


def decode(cipher: str, seed: int) -> str:
    raw = base64.b64decode(cipher)
    chars = bytearray()
    for index in range(len(raw) // 2):
        unit = ((raw[index * 2] << 8) | raw[index * 2 + 1]) ^ mix(seed, index)
        chars.extend(unit.to_bytes(2, "big"))
    return chars.decode("utf-16-be", "surrogatepass")


def encode(value: str, seed: int) -> str:
    raw = value.encode("utf-16-be", "surrogatepass")
    result = bytearray()
    for index in range(len(raw) // 2):
        unit = ((raw[index * 2] << 8) | raw[index * 2 + 1]) ^ mix(seed, index)
        result.extend(unit.to_bytes(2, "big"))
    return base64.b64encode(result).decode("ascii")


def rename(value: str) -> str:
    if value == "Scripts in .minecraft/kimchi/scripts. Edit, then Reload.":
        return "Edit scripts in your existing scripts folder, then Reload."
    return value.replace("KIMCHI", "RICE").replace("Kimchi", "Rice").replace("kimchi", "rice")


def main() -> None:
    maps = json.loads(MAP_FILE.read_text(encoding="utf-8"))
    for variant, mappings in maps.items():
        seeds = {}
        paths = list((SOURCE / variant).rglob("*.java"))
        for path in paths:
            for cipher, seed in CALL.findall(path.read_text(encoding="utf-8", errors="ignore")):
                seeds[cipher] = int(seed)

        additions = {}
        for old, current in list(mappings.items()):
            seed = seeds.get(current)
            if seed is None:
                continue
            value = decode(current, seed)
            if "kimchi" in value.lower():
                updated = encode(rename(value), seed)
                mappings[old] = updated
                additions[current] = updated
        mappings.update(additions)

        edited = 0
        for path in paths:
            original = path.read_text(encoding="utf-8", errors="ignore")

            def replace(match: re.Match[str]) -> str:
                nonlocal edited
                cipher, raw_seed = match.group(1), match.group(2)
                value = decode(cipher, int(raw_seed))
                if "kimchi" not in value.lower():
                    return match.group(0)
                updated = encode(rename(value), int(raw_seed))
                mappings[cipher] = updated
                edited += 1
                return match.group(0).replace('"' + cipher + '"', '"' + updated + '"', 1)

            result = CALL.sub(replace, original)
            if result != original:
                path.write_text(result, encoding="utf-8")
        print(f"{variant}: {edited} encoded source strings renamed")

    MAP_FILE.write_text(json.dumps(maps, ensure_ascii=False, indent=2, sort_keys=True) + "\n", encoding="utf-8")


if __name__ == "__main__":
    main()
