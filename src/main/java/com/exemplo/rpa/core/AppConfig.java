package com.exemplo.rpa.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Carrega application.properties resolvendo placeholders ${VAR:default} via env.
 */
public final class AppConfig {
    private static final Properties PROPS = new Properties();
    static {
        try (InputStream in = AppConfig.class.getResourceAsStream("/application.properties")) {
            if (in != null) PROPS.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Falha ao carregar application.properties", e);
        }
    }

    private AppConfig() {}

    public static String get(String key) {
        String raw = PROPS.getProperty(key);
        if (raw == null) throw new IllegalStateException("Propriedade ausente: " + key);
        return resolve(raw);
    }

    public static boolean getBool(String key) {
        return Boolean.parseBoolean(get(key));
    }

    private static String resolve(String raw) {
        // Resolve ${ENV_VAR:default}
        if (!raw.startsWith("${") || !raw.endsWith("}")) return raw;
        String inside = raw.substring(2, raw.length() - 1);
        int colon = inside.indexOf(':');
        String envName = colon < 0 ? inside : inside.substring(0, colon);
        String def     = colon < 0 ? ""    : inside.substring(colon + 1);
        String v = System.getenv(envName);
        return v != null && !v.isEmpty() ? v : def;
    }
}
