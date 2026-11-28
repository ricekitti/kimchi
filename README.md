# Rice development build

Kimchi is our customized development build based on components extracted from `Snowy (2).exe` (SHA-256 `cae6c3761d0e1f17d9157d5ca5290f9aebc74e7e5b23faa0d6950fafd667f47c`). Our Kimchi branding and dropdown UI changes are layered onto those components. REA classified the supplied file as a native PE without .NET metadata. Its overlay is a 7-Zip self-extracting archive containing `snowy.jar` and `snowy_inject.exe`. The Java manifest identifies `com.snowy.inject.SnowyLoader` as the main class and version `1.13.56`.

## Contents

- `src/loader/`: decompiled Java loader source, resources, native bridge DLL, and four game variant JARs needed at runtime. The injector runs in a command window and detects Minecraft automatically.
- `src/flavors/{mcp,notch,ornithe,srg}/`: decompiled source and resources for each embedded variant. Numeric bytecode class names were renamed to `Recovered_*` for readable Java source. These folders are reference source and currently do not form a clean standalone build.
- `tools/RenameClasses.java`: the bytecode class-name normalization used before decompiling the variants.
- `build.py`: compiles the loader source and packages `dist/snowy.jar` using a JDK 21 or newer. The result targets Java 8 bytecode.
- `build_ui.py`: recompiles the updated dropdown, `/rice` command, development `Licensing.java`, and disabled license `Presence.java` for all four mappings, patches their bundled JARs, then runs `build.py`. It uses a local Minecraft 1.8.9 client, MCP/SRG development JARs, and Minecraft libraries. It downloads pinned ASM and official Ornithe Calamus mapping tools, with SHA-256 checks.
- `rebrand.py` and `branding-map.json`: apply the Rice display text and `/rice` command to the recovered variant bytecode. `build_ui.py` runs this step automatically.
- `src/native/rice_launcher.c`: native Windows console launcher. It carries the JAR as raw bytes in the EXE, verifies its SHA-256 hash, caches it locally, and starts Java.
- `build_exe.py`: compiles the native launcher with MinGW-w64 GCC and builds `dist/Rice-spacing.exe` without 7-Zip.

## Build and smoke check

```powershell
python build.py
java -jar dist/snowy.jar --help
python build_exe.py
dist/Rice-spacing.exe --help
```

After changing the dropdown UI or development licensing code, run `python build_ui.py`. Pass `--game-jar`, `--mcp-jar`, `--srg-jar`, or `--libraries` if those dependencies are elsewhere. The script searches the local essential-loom cache for MCP and SRG JARs by default.

To rebuild the Windows EXE after the JAR is current, use a Windows x64 MinGW-w64 GCC toolchain:

```powershell
python build_exe.py
```

The temporary `Minecraft` class in `build.py` is only a compile-time signature for `Presence.java`; it is **not** included in the JAR. The actual class comes from Minecraft when the agent runs in the game.

## Recovery limits

The rebuilt loader uses the four variant JARs and original native bridge DLL. The dropdown classes in those JARs are rebuilt from source; the remaining variant classes and native bridge are **not fully rebuilt from source**. A direct compile of the complete variant source fails because it depends on Minecraft 1.8.9 mapping-specific APIs and bundled libraries and contains decompiler artifacts. The new EXE is compiled from `src/native/rice_launcher.c`; it is not an archive or 7-Zip self-extractor. Java still needs a JAR path to load the agent, so the launcher verifies and caches that raw embedded JAR under the Windows temp directory. Decompiled code is an approximation of the original program; comments and local names are not recoverable from bytecode.

The `DropdownGui.java` files implement Rice's Adjust-style dropdown. All four bundled variant JARs include the recompiled dropdown classes and Adjust's Tahoma, Tahoma Bold, and icon fonts. `build.py` packages those updated JARs; `build_ui.py` repeats the class compilation after source edits. The complete variant codebase and native bridge remain outside the verified source build boundary.

The dropdown follows the supplied OpenAdjust screenshots and [Click GUI source](https://github.com/yxzeroo/openadjust/blob/main/src/main/java/com/adjustclient/ui/clickgui/ClickGuiScreen.java): six compact tabs in Combat, Exploits, Movement, Player, Render, Configuration order; the same bundled Tahoma fonts and icon font; blue gradient headers; translucent dark rows; draggable headers; and per-tab scrolling. Search filters rows. Configuration shows profiles by default; its header globe opens client controls. Use `/rice config binds` (or `/bryce config binds`) to list the current config's binds in chat, including the permanent Click GUI bind. Modules follow the reference ordering where names match, and duplicate names appear once.

The dropdown sizes the six columns against the physical window width and its GUI scale setting, dims the game backdrop, and hides the HUD while open. Long labels show a tooltip on hover.

This EXE is a development build. The loader and bundled variants accept injection without a license key; license activation and the license presence heartbeat are disabled. The command window shows connection progress and waits for a key before closing. The dropdown loads the Tahoma and icon font files from OpenAdjust's assets, with the Windows Tahoma font as a fallback.

The client title, HUD text, chat labels, injector messages, and in-game command use Rice. The original `com.snowy` package names, bundled JAR entry names, resource paths, and three progress log markers remain as internal compatibility identifiers for the agent. The native bridge is tried first and JVM Attach is the fallback.

The original executable and its payloads were inspected and extracted without running them. The smoke check runs the rebuilt EXE's `--help` path; it does not test injection into Minecraft.
