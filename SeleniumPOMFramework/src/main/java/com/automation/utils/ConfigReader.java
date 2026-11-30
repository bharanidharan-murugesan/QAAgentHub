package com.automation.utils;

import com.automation.exceptions.FrameworkException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = loadProperties();

    private ConfigReader() {
    }

    private static Properties loadProperties() {
        String configuredPath = System.getProperty("config.file", "config/config.properties");
        Path path = Paths.get(configuredPath);
        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(path)) {
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new FrameworkException("Unable to load configuration file: " + path.toAbsolutePath(), exception);
        }
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null) {
            return systemValue.trim();
        }

        String environmentValue = System.getenv(environmentKey(key));
        if (environmentValue != null) {
            return environmentValue.trim();
        }

        return PROPERTIES.getProperty(key, "").trim();
    }

    public static String require(String key) {
        String value = get(key);
        if (value.isBlank()) {
            throw new FrameworkException("Required configuration property is missing: " + key);
        }
        return value;
    }

    private static String environmentKey(String key) {
        return "QA_" + key.replaceAll("[^A-Za-z0-9]", "_").toUpperCase();
    }
}
