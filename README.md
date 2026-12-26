# Force OpenGL

A Fabric mod that makes Minecraft always use OpenGL instead of Vulkan. Put it in your mods folder, nothing to set up.

Minecraft 26.2 to 26.4.1. Older versions don't have Vulkan, so they don't need it. No other mods needed.

- It wins over the Graphics API setting and the launcher's `--graphicsBackend`.
- The Graphics API button in Video Settings is greyed out while the mod is installed. Your own setting comes back when you remove the mod.
- There is no falling back to Vulkan: if OpenGL doesn't work on your PC, Minecraft shows its "no supported graphics backend" error.

## Building

`./gradlew build` builds one jar per Minecraft version into `versions/*/build/libs/` (needs Java 25). Versions are set up in `stonecutter.properties.toml`. Every merge to `main` publishes a release with all jars and `builds.json` for the MC OS launcher.

`./smoketest.sh 26.4.1 26.2` starts the game headless while asking for Vulkan, and checks that it runs on Vulkan without the mod and on OpenGL with it.

## License

GPL-3.0-or-later
