# Kimchi development build

Kimchi is our customized development build based on components extracted from `Snowy (2).exe` (SHA-256 `cae6c3761d0e1f17d9157d5ca5290f9aebc74e7e5b23faa0d6950fafd667f47c`). Our Kimchi branding and dropdown UI changes are layered onto those components. REA classified the supplied file as a native PE without .NET metadata. Its overlay is a 7-Zip self-extracting archive containing `snowy.jar` and `snowy_inject.exe`. The Java manifest identifies `com.snowy.inject.SnowyLoader` as the main class and version `1.13.56`.

## Contents

- `src/loader/`: decompiled Java loader source, resources, native bridge DLL, and four game variant JARs needed at runtime. The injector now uses the supplied Kimchi HTML as its visual reference and opens directly to game selection.
- `src/flavors/{mcp,notch,ornithe,srg}/`: decompiled source and resources for each embedded variant. Numeric bytecode class names were renamed to `Recovered_*` for readable Java source. These folders are reference source and currently do not form a clean standalone build.
- `tools/RenameClasses.java`: the bytecode class-name normalization used before decompiling the variants.
- `build.py`: compiles the loader source and packages `dist/snowy.jar` using a JDK 21 or newer. The result targets Java 8 bytecode.
- `build_ui.py`: recompiles the updated `DropdownGui.java`, development `Licensing.java`, and disabled license `Presence.java` for all four mappings, patches their bundled JARs, then runs `build.py`. It uses a local Minecraft 1.8.9 client, MCP/SRG development JARs, and Minecraft libraries. It downloads pinned ASM and official Ornithe Calamus mapping tools, with SHA-256 checks.
- `rebrand.py` and `branding-map.json`: apply the Kimchi display text and `/kimchi` command to the recovered variant bytecode. `build_ui.py` runs this step automatically.
- `build_exe.py`: assembles `dist/Kimchi-dev-v2.exe` from the rebuilt Java payload and preserved 7-Zip SFX and native bootstrap components in `assets/launcher/`.

## Build and smoke check

```powershell
python build.py
java -jar dist/snowy.jar --help
```

After changing the dropdown UI or development licensing code, run `python build_ui.py`. Pass `--game-jar`, `--mcp-jar`, `--srg-jar`, or `--libraries` if those dependencies are elsewhere. The script searches the local essential-loom cache for MCP and SRG JARs by default.

To rebuild the Windows EXE after the JAR is current:

```powershell
python -m pip install -r requirements-exe.txt
python build_exe.py
```

The temporary `Minecraft` class in `build.py` is only a compile-time signature for `Presence.java`; it is **not** included in the JAR. The actual class comes from Minecraft when the agent runs in the game.

## Recovery limits

The rebuilt loader uses the four variant JARs and original native bridge DLL. The dropdown classes in those JARs are rebuilt from source; the remaining variant classes and native bridge are **not fully rebuilt from source**. A direct compile of the complete variant source fails because it depends on Minecraft 1.8.9 mapping-specific APIs and bundled libraries and contains decompiler artifacts. The EXE reuses the original 7-Zip SFX module and small `snowy_inject.exe` bootstrapper, whose source was not recovered. Decompiled code is an approximation of the original program; comments and local names are not recoverable from bytecode.

The `DropdownGui.java` files contain a screenshot-guided layout and search update. All four bundled variant JARs include the recompiled dropdown classes. `build.py` packages those updated JARs; `build_ui.py` repeats the class compilation after source edits. The complete variant codebase and native bridge remain outside the verified source build boundary.

The dropdown uses six translucent columns placed below the top search bar: Combat, Exploits, Movement, Player, Render, and Configuration. Existing modules are grouped under these headings without adding screenshot-only features. It uses bundled Poppins Regular for the dropdown, hides the font selectors, and omits Scripts. Configuration shows profiles directly; its header plus control opens the original profile manager. Press Enter or click the search bar to filter modules by name. Existing column dragging, module toggles, expansion, and saved custom positions remain available.

The dropdown fits its columns to about 52% of the viewport at 100% scale and starts them about 16% from the left, matching the supplied reference proportions. Saved column positions use offsets from that anchor so changing scale or window size does not pin them to old screen coordinates. Older absolute layouts reset once when this version opens.

This EXE is explicitly a development build. The loader and bundled variants accept injection without a license key; license activation and the license presence heartbeat are disabled. The window displays `Dev build`. The bundled Space Grotesk and subset Noto Sans KR fonts are under the SIL Open Font License; their license files are in `src/loader/`.

The client title, HUD text, chat labels, injector messages, and in-game command now use Kimchi. The original `com.snowy` package names, bundled JAR entry names, resource paths, and three progress log markers remain as internal compatibility identifiers for the recovered native launcher and agent. The Windows self-extractor title is `Kimchi Dev Injector`.

The original executable and its payloads were inspected and extracted without running them. The smoke check runs only the newly compiled JAR's `--help` path; it does not test injection into Minecraft.
