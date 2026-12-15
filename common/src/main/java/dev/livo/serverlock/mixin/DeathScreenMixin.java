package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.reporting.DraftIconButton;
import net.minecraft.client.multiplayer.chat.report.Report;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

@Mixin(DeathScreen.class)
public class DeathScreenMixin extends Screen {
    protected DeathScreenMixin(Component title) {
        super(title);
    }

    @WrapOperation(
        method = "init",
        at = @At(
            value = "NEW",
            target = "(IIIILnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;Lnet/minecraft/client/gui/components/Tooltip;Ljava/util/function/Predicate;)Lnet/minecraft/client/gui/screens/reporting/DraftIconButton;"
        )
    )
    private DraftIconButton quitDraftIconButton(
        int x,
        int y,
        int width,
        int height,
        Component message,
        Button.OnPress onPress,
        Tooltip tooltip,
        Predicate<Report> isRelevant,
        Operation<DraftIconButton> original
    ) {
        return original.call(
            x,
            y,
            width,
            height,
            Component.translatable("menu.quit"),
            (Button.OnPress) (_) -> this.minecraft.stop(),
            null,
            (Predicate<Report>) (_) -> false);
    }

}
