package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.livo.serverlock.ServerLockMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(DisconnectedScreen.class)
public class DisconnectedScreenMixin extends Screen {

    protected DisconnectedScreenMixin(Component title) {
        super(title);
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
    private <T extends LayoutElement> T disconnetedScreenLayout(LinearLayout layout, T backButton, Operation<T> original) {
        Button reconnectButton = Button.builder(Component.translatable("selectServer.select"), unused ->
            {
                ServerAddress sa = ServerAddress.parseString(ServerLockMod.ServerIp);

                ServerData sd = new ServerData(
                    "ServerLock Server",
                    sa.toString(),
                    ServerData.Type.OTHER);

                this.minecraft.execute(() -> ConnectScreen.startConnecting(
                    this,
                    this.minecraft,
                    sa,
                    sd,
                    false,
                    null
                ));
            }).build();

        Button optionsButton = Button.builder(Component.translatable("menu.options"), unused ->
            this.minecraft.setScreen(new OptionsScreen(this, this.minecraft.options))).build();

        Button quitButton = Button.builder(Component.translatable("menu.quit"), unused -> Minecraft.getInstance().stop()).build();

        layout.addChild(reconnectButton);
        layout.addChild(optionsButton);
        layout.addChild(quitButton);

        return backButton;
    }
}
