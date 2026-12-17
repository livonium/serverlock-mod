package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
// import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(PauseScreen.class)
public class PauseScreenMixin extends Screen {
    protected PauseScreenMixin(Component title) {
        super(title);
    }

    @WrapOperation(
        method = "createPauseMenu",
//        slice = @Slice(
//            to = @At(
//                value = "INVOKE",
//                target = "Lnet/minecraft/network/chat/CommonComponents;disconnectButtonLabel(Z)Lnet/minecraft/network/chat/Component;",
//            )
//        ),
        at = @At(
            value = "INVOKE:LAST",
            target = "Lnet/minecraft/client/gui/components/Button;builder(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)Lnet/minecraft/client/gui/components/Button$Builder;"
        )
    )
    private Button.Builder quitButton(
        Component message,
        Button.OnPress onPress,
        Operation<Button.Builder> original
    ) {
        return original.call(
            Component.translatable("menu.quit"),
            (Button.OnPress) unused -> this.minecraft.stop()
        );
    }
}
