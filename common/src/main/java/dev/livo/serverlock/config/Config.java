package dev.livo.serverlock.config;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import dev.livo.serverlock.ServerLockMod;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public record Config(
    String ip,
    @SerializedName("force_title_screen_redirect") boolean forceTitleScreenRedirect,
    @SerializedName("show_minecraft_logo_while_connecting") boolean showMinecraftLogoWhileConnecting
) {
    private static final Path EXTERNAL_CONFIG_PATH = Path.of("config", "serverlock.json");
    private static final String INTERNAL_CONFIG_RESOURCE_PATH = "/assets/serverlock/config.json";

    private static final Gson GSON = new Gson();
    private static volatile Config instance;

    public Config {
        if (ip == null || ip.isBlank()) {
            throw new IllegalStateException("ServerLock IP entry in config cannot be blank or null.");
        }

        if (forceTitleScreenRedirect) {
            ServerLockMod.Logger.warn("force_title_screen_redirect has been set to true. This may cause issues for other mods.");
        }
    }

    public static synchronized Config getInstance() {
        if (instance == null) instance = loadConfigFromDisk();
        return instance;
    }

    private static Config loadConfigFromDisk() {
        if (Files.isRegularFile(EXTERNAL_CONFIG_PATH)) {
            if (Files.isReadable(EXTERNAL_CONFIG_PATH)) {
                try (InputStream s = new FileInputStream(EXTERNAL_CONFIG_PATH.toFile())) {
                    return GSON.fromJson(new InputStreamReader(s, StandardCharsets.UTF_8), Config.class);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to load ServerLock config from disk", e);
                }
            } else {
                ServerLockMod.Logger.warn("ServerLock is unable to access the external config. Loading internal config...");
                return loadInternalConfig();
            }
        } else {
            return loadInternalConfig();
        }
    }

    private static Config loadInternalConfig() {
        try(InputStream s = Config.class.getResourceAsStream(INTERNAL_CONFIG_RESOURCE_PATH)) {
            if (s == null) throw new IllegalArgumentException("ServerLock internal config is empty!");
            return GSON.fromJson(new InputStreamReader(s, StandardCharsets.UTF_8), Config.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load internal ServerLock config", e);
        }
    }
}