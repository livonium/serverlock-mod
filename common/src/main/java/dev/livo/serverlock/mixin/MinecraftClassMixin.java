package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.livo.serverlock.ServerLockMod;
import dev.livo.serverlock.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Minecraft.class)
public class MinecraftClassMixin {

    @WrapMethod(method = "setScreenAndShow")
    private void setScreenTitleRedirect(Screen screen, Operation<Void> original) {
        if (Config.getInstance().forceTitleScreenRedirect() && screen instanceof TitleScreen) {
            ServerLockMod.Logger.warn("Minecraft$setScreenAndShow has been triggered for TitleScreen.class. Redirecting...");
            ServerLockMod.connectToServer(null, (Minecraft) (Object) this);
        } else {
            original.call(screen);
        }
    }
}
