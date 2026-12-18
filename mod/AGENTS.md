# Maintaining the Stillwater Fabric Mod

Start with [README](README.md) for the build and [FILES](docs/FILES.md) for each file and the state transitions. [GALLERY](docs/GALLERY.md) shows the actual client screens. The code in this folder is the client Mod. The standalone launcher, server data, map mods and user profiles are separate projects.

## Before editing

- Inspect the installed version in fabric.mod.json and the planner title in BatchPlannerScreen. Loader ID batch_grindstone and package hk.anson.grind predate the Stillwater display name. Preserve the ID, package and saved binding IDs during cosmetic changes.
- Trace registration from BatchClient and the five mixins in batch-grindstone.mixins.json. Only injected classes belong to hk.anson.grind.mixin. No decompiled game code or user configuration is needed for this project.
- The only language source is assets/batch_grindstone/lang. Keep zh_hk and zh_tw independent. Translate every key, preserve argument order and test actual text after a language reload. Use BatchText.tr and the live key label. BatchKeys owns the single category. Each new binding needs a unique stable ID and a deliberate sort position.
- The client runs on the game thread. Keep inventory operations tied to one live menu and world. A copied stack or cached coordinate is a hint until verified again. Stop on manual input, stale state or timeout. Leave ordinary server validation in control. Avoid overlapping rod, food, walking and menu jobs.
- Treat planning, collection and anvil crafting as distinct actions. Fetching must never spend levels. Keep confirmation for crafting and grindstone removal. Do not add drop actions as a shortcut to handle a full inventory.

## Verification and release

1. Read the relevant test in test/ before changing behavior. Add a regression case and call it from Smoke if introducing a new test class. Run build.py with --test as documented. Use a disposable client profile for visual checks. Never replace the user's JAR or touch a running world as part of the build.
2. If changing Minecraft version, review nested Fabric modules, mixin targets and method descriptors, loader path, the API floor, screen callbacks, and menu slot layout. Test with and without optional compatibility mods.
3. For a requested release update fabric.mod.json, BatchPlannerScreen, this folder's README and all nine project download guides together. Keep the language selector first, then an illustrated introduction, features, downloads, updates and an index. Lead with fishing and its right-click start, J and K. Show chest and grindstone actions before the optional Y planner. Match both flowcharts to the shipped behavior and localize button names from the JSON files. Preserve the existing README filenames. Check each local link and match screenshots to the locale in assets/batch_grindstone/lang. Recheck UI screenshots, licensing, English fallback and release URLs. Package only the artifacts documented in the build guide. Exclude logs, accounts, private worlds, third-party game libraries, caches and test harnesses.
4. Releases use mod-vX.Y.Z. Preserve the independent app's latest tag when publishing a Mod release so its updater keeps working.
