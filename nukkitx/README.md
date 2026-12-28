# Chunky for PowerNukkitX

This module ports [Chunky](https://github.com/pop4959/Chunky) to
[PowerNukkitX](https://github.com/PowerNukkitX/PowerNukkitX), a Minecraft **Bedrock Edition**
server software. It reuses the shared `chunky-common` module and only provides the
PowerNukkitX-specific platform implementation.

## Target

- PowerNukkitX `org.powernukkitx` package (2.x / 3.x API).
- Java 21 (the minimum required by PowerNukkitX). The module is compiled to Java 21 bytecode
  even though the rest of the repository builds with a newer toolchain.
- The PowerNukkitX server API is fetched at build time from the **GitHub release asset**
  (`PowerNukkitX/PowerNukkitX` release `3.0.8`) and used as a `compileOnly` dependency. This
  avoids the official `repo.powernukkitx.org` maven repository, which is not reliably reachable
  from CI (and whose jitpack build is currently broken). The jar is provided by the server at
  runtime and is not bundled into the plugin.

## Building

```bash
./gradlew :chunky-nukkitx:shadowJar
```

The output jar is `nukkitx/build/libs/Chunky-NukkitX-<version>.jar`. Drop it into your
server's `plugins/` folder and restart.

## Platform notes

Bedrock Edition differs from Java Edition in a few areas, so some Chunky features behave
differently or are unavailable:

- **Trim** (`/chunky trim`) and the Anvil **region-status** optimisation are not available.
  Bedrock worlds are stored in LevelDB rather than Anvil `.mca` region files, so
  `World#getDirectory` returns empty and these features are disabled automatically.
- **World border** (`/chunky worldborder`) is synthetic. PowerNukkitX has no Java-style world
  border, so the border is reported as centred on the world spawn with the Bedrock world limit
  as its radius.
- **Particles / sounds** (`playEffect` / `playSound`) are best-effort: Bukkit-style effect and
  sound names do not map directly onto Bedrock Edition, so effects are a no-op and sounds are
  played using the raw name.
- **Tab completion** of sub-commands is not implemented; use `/chunky help` to list commands.
