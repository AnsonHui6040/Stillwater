# Stillwater for Forge

Install only one Stillwater JAR in the client profile. Use the [tested Forge build](../docs/TESTS-1.9.md) for your Minecraft version. Forge does not require Fabric API. Keep the server unchanged. Forge is unavailable for Minecraft 1.21.2. Use Fabric or NeoForge for that version.

## Build

Use Java 25, Python 3.11 or later, curl and the [shared build prerequisites](../README.md). Start in the mod directory.

    python3 versions/all.py "$HOME/.minecraft"
    python3 forge/build_forge.py
    python3 forge/verify_forge.py

The first step prepares the named game classes, compiler and MixinExtras. The second reads the pinned Forge installer manifests, fetches the declared compile dependencies and verifies their checksums. It writes a loader-specific input in this directory. Run the [universal build](../README.md) for the single distribution JAR. Only the project classes, resources, metadata and licence belong in the distribution.

## Version selection

The Fabric release retains its own entry point. For Forge, the build reuses the Java sources in the parent directory and the Minecraft adaptations from versions/adapt.py, before any Fabric remapping. The build uses a standard Mixin redirect for manual rod use. ForgeEvents binds client ticks, key mappings, block use and screen callbacks to Forge events. Generated sources are available under work for inspection.

Each Minecraft version has separate classes. Target reads the active game version from the loader. Selector uses that same version to select mixins before the client entry point loads the matching implementation. The declared game versions, target list and installed classes must agree. Never fall back to the nearest version.

## Updating

Pin the new Minecraft and Forge versions with the corresponding artifact checksums. Review the generated event bindings and mixin targets. Verify that the single packaged file starts with every supported client and exercise the multiplayer scenarios in the test report before publishing. Keep the standalone app updater on its own GitHub Latest release.
