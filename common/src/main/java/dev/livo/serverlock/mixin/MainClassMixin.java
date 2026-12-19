package dev.livo.serverlock.mixin;

import dev.livo.serverlock.ServerLockMod;
import dev.livo.serverlock.config.Config;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.Optionull;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.main.Main;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Main.class)
public class MainClassMixin {

    @Shadow
    private static @Nullable String unescapeJavaArgument(@Nullable String arg) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    private static <T> T parseArgument(OptionSet optionSet, OptionSpec<T> optionSpec) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    /**
     * @author livonium
     * @reason Force Minecraft to always quick join a server (ServerLock).
     */
    @Overwrite
    private static GameConfig.QuickPlayVariant getQuickPlayVariant(OptionSet optionSet, OptionSpec<String> quickPlaySingleplayerOption, OptionSpec<String> quickPlayMultiplayerOption, OptionSpec<String> quickPlayRealmsOption) {
        ServerLockMod.ServerIp = optionSet.has(quickPlayMultiplayerOption)
            ? unescapeJavaArgument(parseArgument(optionSet, quickPlayMultiplayerOption))
            : Config.getInstance().ip();

        return Optionull.mapOrDefault(ServerLockMod.ServerIp, GameConfig.QuickPlayMultiplayerData::new, GameConfig.QuickPlayVariant.DISABLED);
    }
}
