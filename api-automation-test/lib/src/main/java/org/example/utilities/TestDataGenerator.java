package org.example.utilities;

import java.util.UUID;

public class TestDataGenerator {

    public static String uniqueEmail() {
        return "qa_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    public static String uniqueNis() {
        return String.valueOf(System.currentTimeMillis()).substring(3);
    }
}