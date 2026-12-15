package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.reporting.DraftIconButton;
import net.minecraft.client.multiplayer.chat.report.Report;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
// import org.spongepowered.asm.mixin.injection.Slice;

import java.util.function.Predicate;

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
            value = "NEW",
            target = "(IILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;Lnet/minecraft/client/gui/components/Tooltip;Ljava/util/function/Predicate;)Lnet/minecraft/client/gui/screens/reporting/DraftIconButton;"
        )
    )
    private DraftIconButton quitDraftIconButton(
        int width,
        int height,
        Component message,
        Button.OnPress onPress,
        Tooltip tooltip,
        Predicate<Report> isRelevant,
        Operation<DraftIconButton> original
    ) {
        return original.call(
            width,
            height,
            Component.translatable("menu.quit"),
            (Button.OnPress) (_) -> this.minecraft.stop(),
            null,
            (Predicate<Report>) (_) -> false);
    }
}
