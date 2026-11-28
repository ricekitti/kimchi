# Snowy recovered source

Recovered from `Snowy (2).exe` (SHA-256 `cae6c3761d0e1f17d9157d5ca5290f9aebc74e7e5b23faa0d6950fafd667f47c`). REA classified the supplied file as a native PE without .NET metadata. Its overlay is a 7-Zip self-extracting archive containing `snowy.jar` and `snowy_inject.exe`. The Java manifest identifies `com.snowy.inject.SnowyLoader` as the main class and version `1.13.56`.

## Contents

- `src/loader/`: decompiled Java loader source and the original resources, native bridge DLL, and four game variant JARs needed at runtime.
- `src/flavors/{mcp,notch,ornithe,srg}/`: decompiled source and resources for each embedded variant. Numeric bytecode class names were renamed to `Recovered_*` for readable Java source. These folders are reference source and currently do not form a clean standalone build.
- `tools/RenameClasses.java`: the bytecode class-name normalization used before decompiling the variants.
- `build.py`: compiles the loader source and packages `dist/snowy.jar` using a JDK 21 or newer. The result targets Java 8 bytecode.

## Build and smoke check

```powershell
python build.py
java -jar dist/snowy.jar --help
```

The temporary `Minecraft` class in `build.py` is only a compile-time signature for `Presence.java`; it is **not** included in the JAR. The actual class comes from Minecraft when the agent runs in the game.

## Recovery limits

The rebuilt loader uses the original four variant JARs and original native bridge DLL. Those variants and the native bridge are therefore **not fully rebuilt from source**. A direct compile of the variant source fails because the original bytecode refers to Minecraft 1.8.9 classes in the default package, uses mapping-specific APIs and bundled libraries, and contains decompiler artifacts. The small `snowy_inject.exe` bootstrapper is also preserved only as a recovered binary outside this source tree. Decompiled code is an approximation of the original program; comments and local names are not recoverable from bytecode.

The original executable and its payloads were inspected and extracted without running them. The smoke check runs only the newly compiled JAR's `--help` path; it does not test injection into Minecraft.
