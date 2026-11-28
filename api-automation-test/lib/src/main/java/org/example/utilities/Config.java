package org.example.utilities;

import io.restassured.RestAssured;

public class Config {

    public static final String BASE_URL = "https://api.rizqifauzan.com";

    public static void setup() {
        RestAssured.baseURI = BASE_URL;
    }
}
