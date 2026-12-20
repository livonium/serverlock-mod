package dev.livo.serverlock;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServerLockMod {
    public static final Logger Logger = LoggerFactory.getLogger("serverlock");
    public static String ServerIp;

    public static void connectToServer(Screen screen, Minecraft client) {
        ServerAddress sa = ServerAddress.parseString(ServerLockMod.ServerIp);

        ServerData sd = new ServerData(
            "ServerLock Server",
            sa.toString(),
            ServerData.Type.OTHER);

        client.execute(() -> ConnectScreen.startConnecting(
            screen,
            client,
            sa,
            sd,
            true,
            null
        ));
    }
}