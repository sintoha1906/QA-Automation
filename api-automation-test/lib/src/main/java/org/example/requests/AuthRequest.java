package org.example.requests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class AuthRequest {

    public static Response register(String nama, String email, String password) {
        Map<String, String> body = new HashMap<>();
        body.put("nama", nama);
        body.put("email", email);
        body.put("password", password);

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/auth/register");
    }

    public static Response login(String email, String password) {
        Map<String, String> body = new HashMap<>();
        body.put("email", email);
        body.put("password", password);

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/auth/login");
    }

    public static String getToken(String email, String password) {
        return login(email, password).jsonPath().getString("data.token");
    }
}