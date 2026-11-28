package org.example.utilities;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.InputStream;

public class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static JsonNode read(String fileName) {
        try (InputStream stream = JsonDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/" + fileName)) {
            if (stream == null) {
                throw new RuntimeException("Test data file not found: " + fileName);
            }
            return MAPPER.readTree(stream);
        } catch (Exception e) {
            throw new RuntimeException("Cannot read test data: " + fileName, e);
        }
    }
}