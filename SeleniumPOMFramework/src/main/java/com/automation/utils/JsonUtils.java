package com.automation.utils;

import com.automation.exceptions.FrameworkException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class JsonUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static JsonNode read(Path path) throws IOException {
        return MAPPER.readTree(path.toFile());
    }

    public static List<Map<String, String>> readObjectArray(Path path) throws IOException {
        JsonNode root = read(path);
        if (root == null || !root.isArray()) {
            throw new IOException("Expected a JSON array at the root of " + path);
        }

        List<Map<String, String>> rows = new ArrayList<>();
        for (JsonNode node : root) {
            if (!node.isObject()) {
                throw new IOException("Expected each test-data array entry to be a JSON object in " + path);
            }
            Map<String, String> values = new LinkedHashMap<>();
            Iterator<Map.Entry<String, JsonNode>> fields = node.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> field = fields.next();
                values.put(field.getKey(), field.getValue().isNull() ? "" : field.getValue().asText());
            }
            rows.add(values);
        }
        return rows;
    }

    public static Optional<String> getText(JsonNode root, String jsonPointer) {
        JsonNode value = root.at(jsonPointer);
        if (value.isMissingNode() || value.isNull()) {
            return Optional.empty();
        }
        if (value.isValueNode()) {
            return Optional.of(value.asText());
        }
        try {
            return Optional.of(MAPPER.writeValueAsString(value));
        } catch (IOException exception) {
            throw new FrameworkException("Unable to serialize JSON value at " + jsonPointer, exception);
        }
    }
}
