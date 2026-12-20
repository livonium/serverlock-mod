package dev.livo.serverlock.mixin;

import dev.livo.serverlock.ServerLockMod;
import dev.livo.serverlock.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftClassMixin {

    @Inject(
        method = "setScreen",
        at = @At("HEAD"),
        cancellable = true
    )
    private void setTitleScreenRedirect(Screen screen, CallbackInfo ci) {
        if (Config.getInstance().forceTitleScreenRedirect() && screen instanceof TitleScreen) {
            ServerLockMod.Logger.warn("Minecraft$setScreen has been triggered for TitleScreen.class. Redirecting...");
            ServerLockMod.connectToServer(null, (Minecraft) (Object) this);
            ci.cancel();
        }
    }
}
