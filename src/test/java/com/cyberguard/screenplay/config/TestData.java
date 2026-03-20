package com.cyberguard.screenplay.config;

import java.io.InputStream;
import java.util.Properties;

public final class TestData {

    public static final String BASE_URL = readBaseUrl();

    public static final String ADMIN_USERNAME = read("ADMIN_USERNAME", "admin");
    public static final String ADMIN_PASSWORD = read("ADMIN_PASSWORD", "AdminSofka123456");

    public static final String AMENAZA_TIPO_VALIDA = read("THREAT_VALID_TYPE", "malware");
    public static final String AMENAZA_SEVERIDAD_VALIDA = read("THREAT_VALID_SEVERITY", "high");
    public static final String AMENAZA_IP_VALIDA = read("THREAT_VALID_SOURCE_IP", "192.168.1.100");
    public static final String AMENAZA_IP_INVALIDA = read("THREAT_INVALID_SOURCE_IP", "10.10.10.10");

    private static String read(String key, String fallback) {
        String fromProperty = System.getProperty(key);
        if (fromProperty != null && !fromProperty.isBlank()) {
            return fromProperty;
        }
        String fromEnv = System.getenv(key);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }
        return fallback;
    }

    private static String readBaseUrl() {
        String fromProperty = System.getProperty("webdriver.base.url");
        if (fromProperty != null && !fromProperty.isBlank()) {
            return fromProperty;
        }

        String fromEnv = System.getenv("BASE_URL");
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }

        try (InputStream input = TestData.class.getClassLoader().getResourceAsStream("serenity.properties")) {
            if (input != null) {
                Properties properties = new Properties();
                properties.load(input);
                String fromFile = properties.getProperty("webdriver.base.url");
                if (fromFile != null && !fromFile.isBlank()) {
                    return fromFile;
                }
            }
        } catch (Exception ignored) {
        }

        throw new IllegalStateException("No se pudo resolver webdriver.base.url desde configuración.");
    }

    private TestData() {
    }
}