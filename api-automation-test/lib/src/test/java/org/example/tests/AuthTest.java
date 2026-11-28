package org.example.tests;

import com.fasterxml.jackson.databind.JsonNode;
import io.restassured.response.Response;
import org.example.requests.AuthRequest;
import org.example.utilities.Config;
import org.example.utilities.JsonDataReader;
import org.example.utilities.TestDataGenerator;
import org.junit.BeforeClass;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class AuthTest {

    @BeforeClass
    public static void setUp() {
        Config.setup();
    }

    @Test
    public void testRegisterWithValidData() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String nama = user.get("nama").asText();
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        Response response = AuthRequest.register(nama, email, password);

        System.out.println("REGISTER status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(201, response.getStatusCode());
        assertTrue(response.jsonPath().getBoolean("success"));
        assertEquals("Registrasi berhasil", response.jsonPath().getString("message"));
        assertEquals(email, response.jsonPath().getString("data.email"));
        assertEquals(nama, response.jsonPath().getString("data.nama"));
    }

    @Test
    public void testLoginWithValidCredentials() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String nama = user.get("nama").asText();
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(nama, email, password);
        Response response = AuthRequest.login(email, password);

        System.out.println("LOGIN status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(200, response.getStatusCode());
        assertTrue(response.jsonPath().getBoolean("success"));
        assertEquals(email, response.jsonPath().getString("data.user.email"));
        assertNotNull(response.jsonPath().getString("data.token"));
    }

    @Test
    public void testLoginWithWrongPassword() {
        JsonNode data = JsonDataReader.read("users.json");
        String nama = data.get("validUser").get("nama").asText();
        String password = data.get("validUser").get("password").asText();
        String wrongPassword = data.get("wrongPasswordUser").get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(nama, email, password);
        Response response = AuthRequest.login(email, wrongPassword);

        System.out.println("LOGIN WRONG PASSWORD status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(401, response.getStatusCode());
        assertFalse(response.jsonPath().getBoolean("success"));
        assertEquals("Email atau password salah", response.jsonPath().getString("error"));
    }
}