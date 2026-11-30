package com.automation.support;

import com.automation.utils.ConfigReader;
import org.testng.SkipException;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TestDataResolver {
    private static final Pattern ENVIRONMENT_PLACEHOLDER = Pattern.compile("^\\$\\{([A-Z0-9_]+)}$");

    private TestDataResolver() {
    }

    public static String requiredEnvironmentValue(String environmentName) {
        if (environmentName == null || environmentName.isBlank()) {
            throw new SkipException("A test-data environment variable name is not configured.");
        }
        String value = System.getenv(environmentName);
        if (value == null || value.isBlank()) {
            throw new SkipException("Authorized test data is unavailable; set environment variable " + environmentName + ".");
        }
        return value;
    }

    public static String resolveValue(String value) {
        if (value == null || value.isBlank()) {
            return value == null ? "" : value;
        }
        Matcher matcher = ENVIRONMENT_PLACEHOLDER.matcher(value);
        if (!matcher.matches()) {
            return value;
        }
        return requiredEnvironmentValue(matcher.group(1));
    }

    public static String requiredConfig(String key, String prerequisite) {
        String value = ConfigReader.get(key);
        if (value.isBlank()) {
            throw new SkipException("Test prerequisite unavailable: " + prerequisite + " (configure " + key + ").");
        }
        return value;
    }

    public static String requiredValue(Map<String, String> row, String key) {
        String value = row.get(key);
        if (value == null) {
            throw new SkipException("Test-data field is missing: " + key + ".");
        }
        return value;
    }
}
