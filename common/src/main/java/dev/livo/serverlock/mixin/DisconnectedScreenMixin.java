package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.livo.serverlock.ServerLockMod;
import dev.livo.serverlock.config.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LayoutSettings;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(DisconnectedScreen.class)
public class DisconnectedScreenMixin extends Screen {
    @Unique private final LogoRenderer serverLock_Mod$logoRenderer = new LogoRenderer(false);

    protected DisconnectedScreenMixin(Component title) {
        super(title);
    }

    @Override
    public void extractRenderState(@NonNull GuiGraphicsExtractor graphics) {
        if (Config.getInstance().showMinecraftLogoWhileConnecting())
            serverLock_Mod$logoRenderer.extractRenderState(graphics, this.width, 1.0F);

        super.extractRenderState(graphics);
    }

    @WrapOperation(
        method = "init",
        at = @At(
            value = "INVOKE:FIRST",
            target = "Lnet/minecraft/client/gui/layouts/LinearLayout;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
        )
    )
    private <T extends LayoutElement> T initAdjustLayout(LinearLayout layout, T element, Operation<T> original) {
        if (element instanceof StringWidget) {
            if (Config.getInstance().showMinecraftLogoWhileConnecting()) {
                LayoutSettings titleSettings = layout.newCellSettings().paddingTop(48);
                return layout.addChild(element, titleSettings);
            }
        } else {
            ServerLockMod.Logger.error("Hooked into the wrong LinearLayout$addChild call! Restoring state...", new IllegalStateException());
        }

        return original.call(layout, element);
    }

    @WrapOperation(
        method = "init",
        slice = @Slice(
            from = @At(
                value = "INVOKE",
                target = "Lnet/minecraft/client/gui/components/Button;builder(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)Lnet/minecraft/client/gui/components/Button$Builder;")
        ),
        at = @At(
            value = "INVOKE:ONE",
            target = "Lnet/minecraft/client/gui/layouts/LinearLayout;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;"
        )
    )
    private <T extends LayoutElement> T initAddButtons(LinearLayout layout, T element, Operation<T> original) {
        Button reconnectButton = Button.builder(Component.translatable("selectServer.select"),
            _ -> ServerLockMod.connectToServer(this, this.minecraft)).build();

        Button optionsButton = Button.builder(Component.translatable("menu.options"),
            _ -> this.minecraft.setScreenAndShow(new OptionsScreen(this, this.minecraft.options))).build();

        Button quitButton = Button.builder(Component.translatable("menu.quit"),
            _ -> Minecraft.getInstance().stop()).build();

        layout.addChild(reconnectButton);
        layout.addChild(optionsButton);
        layout.addChild(quitButton);

        return element;
    }
}
