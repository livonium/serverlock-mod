package dev.livo.serverlock.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.livo.serverlock.config.Config;
import io.netty.channel.ChannelFuture;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.LogoRenderer;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import static net.minecraft.client.gui.screens.ConnectScreen.ABORT_CONNECTION;

@Mixin(ConnectScreen.class)
public class ConnectScreenMixin extends Screen {
    @Shadow private boolean aborted;
    @Shadow private volatile Connection connection;
    @Shadow private ChannelFuture channelFuture;

    @Unique private final LogoRenderer serverlock$logoRenderer = new LogoRenderer(false);

    protected ConnectScreenMixin(Component title) {
        super(title);
    }

    @WrapOperation(
        method = "extractRenderState",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;centeredText(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;III)V"
        )
    )
    private void extractLogoRendererRenderState(GuiGraphicsExtractor graphics, Font font, Component text, int x, int y, int color, Operation<Void> original) {
        if (Config.getInstance().showMinecraftLogoWhileConnecting()) {
            serverlock$logoRenderer.extractRenderState(graphics, this.width, 1.0F);
            original.call(graphics, font, text, x, y+24, color);
        } else {
            original.call(graphics, font, text, x, y, color);
        }
    }

    @WrapOperation(
        method = "init",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/components/Button;builder(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)Lnet/minecraft/client/gui/components/Button$Builder;"
        )
    )
    private Button.Builder<?> quitButtonBuilder(
        Component message,
        Button.OnPress onPress,
        Operation<Button.Builder<?>> original
    ) {
        return original.call(
            Component.translatable("menu.quit"),
            (Button.OnPress) _ -> {
                synchronized(this) {
                    this.aborted = true;
                    if (this.channelFuture != null) {
                        this.channelFuture.cancel(true);
                        this.channelFuture = null;
                    }

                    if (this.connection != null) {
                        this.connection.disconnect(ABORT_CONNECTION);
                    }
                }
                this.minecraft.stop();
            }
        );
    }
}
