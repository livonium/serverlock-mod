package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.livo.serverlock.ServerLockMod;
import dev.livo.serverlock.config.Config;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Main.class)
public class MainClassMixin {

    @Shadow
    private static String unescapeJavaArgument(String arg) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @Shadow
    private static <T> T parseArgument(OptionSet optionSet, OptionSpec<T> optionSpec) {
        throw new UnsupportedOperationException("Implemented via mixin");
    }

    @WrapOperation(
        method = "main",
        at = @At(
            value = "NEW",
            target = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/client/main/GameConfig$QuickPlayData;"
        )
    )
    private static GameConfig.QuickPlayData quickPlayMultiplayer(
        String path,
        String singleplayer,
        String multiplayer,
        String realms,
        Operation<GameConfig.QuickPlayData> original)
    {
        ServerLockMod.ServerIp = multiplayer != null? multiplayer : Config.getInstance().ip();
        return original.call(path, null, ServerLockMod.ServerIp, null);
    }
}
