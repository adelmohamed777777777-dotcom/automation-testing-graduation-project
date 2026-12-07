package com.orangehrm.automation.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/** Reads a named array from testData.json and converts it to a TestNG DataProvider structure. */
public final class JsonReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonReader() {
    }

    public static Object[][] getData(String key) {
        try (InputStream in = JsonReader.class.getClassLoader().getResourceAsStream("testData.json")) {
            if (in == null) {
                throw new IllegalStateException("testData.json not found on classpath");
            }
            JsonNode node = MAPPER.readTree(in).get(key);
            if (node == null) {
                throw new IllegalArgumentException("Key '" + key + "' not found in testData.json");
            }
            List<Map<String, String>> rows =
                    MAPPER.convertValue(node, new TypeReference<List<Map<String, String>>>() { });
            Object[][] data = new Object[rows.size()][1];
            for (int i = 0; i < rows.size(); i++) {
                data[i][0] = rows.get(i);
            }
            return data;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read testData.json", e);
        }
    }
}
