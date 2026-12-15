package dev.livo.serverlock.config;

import com.google.gson.Gson;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public record Config(
    String ip
) {
    private static final Gson GSON = new Gson();
    private static Config config;

    public static Config load() {
        if (config == null) config = loadConfigFromDisk();
        return config;
    }

    private static Config loadConfigFromDisk() {
        Path externalConfigPath = Path.of("config", "serverlock.json");
        if (Files.isRegularFile(externalConfigPath)) {
            try (InputStream s = new FileInputStream(externalConfigPath.toFile())) {
                return GSON.fromJson(new InputStreamReader(s, StandardCharsets.UTF_8), Config.class);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            return loadInternalConfig();
        }
    }

    private static Config loadInternalConfig() {
        try(InputStream s = Config.class.getResourceAsStream("/assets/serverlock/config.json")) {
            if (s == null) throw new IllegalArgumentException("ServerLock Config is Empty!");
            return GSON.fromJson(new InputStreamReader(s, StandardCharsets.UTF_8), Config.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}