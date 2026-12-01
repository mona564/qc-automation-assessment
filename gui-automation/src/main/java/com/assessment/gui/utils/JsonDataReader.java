package com.assessment.gui.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/** Reads a JSON array under a given key from a classpath file and maps each item to a type. */
public final class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {
    }

    public static <T> List<T> readList(String resourcePath, String key, Class<T> type) {
        try (InputStream input = JsonDataReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalStateException("Test data file not found: " + resourcePath);
            }
            JsonNode node = MAPPER.readTree(input).path(key);
            if (!node.isArray()) {
                throw new IllegalStateException("Key '" + key + "' is not a JSON array in " + resourcePath);
            }
            List<T> items = new ArrayList<>();
            for (JsonNode item : node) {
                items.add(MAPPER.treeToValue(item, type));
            }
            return items;
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read test data: " + resourcePath, e);
        }
    }
}
