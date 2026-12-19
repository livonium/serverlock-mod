![ServerLock Logo](./banner.png)

## A lightweight Minecraft mod to force the game to stay inside a pre-defined server.

### Who is this for?

Server maintainers who use customized modpacks and want a kiosk-like multiplayer experience.

Also quite useful for private servers where you want to send a surprise modpack to a friend
without telling them what it's about.

### What versions does it support?

Currently, ServerLock supports the following Minecraft releases:

#### Forge & Fabric (single .jar):
* 1.20.1 (bundles in LlamaLad7's MixinExtras 0.5.5 library)

#### NeoForge & Fabric (single .jar):
* 1.20.4, 1.20.6 (individual branches)
* 1.21, 1.21.1, 1.21.2, 1.21.3, 1.21.4, 1.21.5 (`1.21-1.21.5` branch)
* 1.21.6, 1.21.7, 1.21.8, 1.21.9, 1.21.10, 1.21.11 (`1.21.6-1.21.11` branch)
* 26.1, 26.1.1, 26.1.2, 26.2, 26.3 (`26.1-26.2` branch)
* 26.3 (`26.3` branch)
* 26.4, 26.4.1 (`26.4+` branch)

There are currently *no plans* to add support for individual snapshots, as those break often
and aren't played much after new ones come out. There are also currently *no plans* to support
Forge above Minecraft 1.20.1, or provide specific support for Quilt Loader (beyond Fabric support).

### Build

ServerLock was developed using IntelliJ, so it's currently the only IDE supported.

1. Clone the repository (`livonium/serverlock-mod`) via New > Project from Version Control...
   * Make a shallow copy to not have to pull all previous ServerLock commits
2. Select the respective branch in the Git menu (`Alt`+`9` on Windows & Linux, `Cmd`+`9` on macOS)
3. Select the proper JDK version (you can view it in [gradle.properties](./gradle.properties)) via File > Project Structure... > Project > Language Level
4. Let Gradle fully import the project (it might take a while)
5. Run `gradle build`, then locate the mod in `build/libs`

### Credits

A huge amount of thanks to:
* jaredlll08 for the [MultiLoader Template](https://github.com/jaredlll08/MultiLoader-Template) which I used to make this project,
* LlamaLad7 for the [MixinExtras library](https://github.com/LlamaLad7/MixinExtras) which is used by 99% of this mod,
* MadPixel for the amazing [MineCrafter font](https://www.dafont.com/minecrafter.font) which I used to make the mod's banner image; and
* PacifistMC for [Forgix](https://github.com/PacifistMC/Forgix), which I use to combine the jars for Fabric and NeoForge for Minecraft 1.21.11 and lower.

### License

ServerLock's code is licensed under the [MIT License](./LICENSE).

The icon and banner images (labeled as `icon.png` and `banner.png` throughout the codebase) are subject to the [Minecraft EULA](https://www.minecraft.net/en-us/eula).
Some, or the whole of their assets are property of Mojang AB and Microsoft Corporation.