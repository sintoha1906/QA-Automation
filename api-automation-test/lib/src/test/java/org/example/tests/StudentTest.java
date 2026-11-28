package org.example.tests;

import com.fasterxml.jackson.databind.JsonNode;
import io.restassured.response.Response;
import org.example.requests.AuthRequest;
import org.example.requests.StudentRequest;
import org.example.utilities.Config;
import org.example.utilities.JsonDataReader;
import org.example.utilities.TestDataGenerator;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class StudentTest {

    @BeforeClass
    public static void setUp() {
        Config.setup();
    }

    @Test
    public void testGetCurrentUser() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String nama = user.get("nama").asText();
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(nama, email, password);
        String token = AuthRequest.getToken(email, password);

        Response response = StudentRequest.getCurrentUser(token);

        System.out.println("GET CURRENT USER status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(200, response.getStatusCode());
        assertTrue(response.jsonPath().getBoolean("success"));
        assertEquals(email, response.jsonPath().getString("data.email"));
        assertEquals(nama, response.jsonPath().getString("data.nama"));
        assertNotNull(response.jsonPath().getString("data.id"));
    }

    @Test
    public void testCreateStudent() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(user.get("nama").asText(), email, password);
        String token = AuthRequest.getToken(email, password);

        String nis = TestDataGenerator.uniqueNis();
        Response response = StudentRequest.createStudent(
                token, "Budi Santoso", nis, "X-IPA-1", "IPA");

        System.out.println("CREATE STUDENT status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(201, response.getStatusCode());
        assertTrue(response.jsonPath().getBoolean("success"));
        assertEquals("Siswa berhasil ditambahkan", response.jsonPath().getString("message"));
        assertEquals("Budi Santoso", response.jsonPath().getString("data.nama"));
        assertEquals(nis, response.jsonPath().getString("data.nis"));
        assertEquals("X-IPA-1", response.jsonPath().getString("data.kelas"));
        assertEquals("IPA", response.jsonPath().getString("data.jurusan"));
        assertNotNull(response.jsonPath().getString("data.id"));
    }

    @Test
    public void testGetAllStudents() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(user.get("nama").asText(), email, password);
        String token = AuthRequest.getToken(email, password);

        String nis = TestDataGenerator.uniqueNis();
        StudentRequest.createStudent(token, "Siti Aminah", nis, "X-IPA-1", "IPA");

        Response response = StudentRequest.getAllStudents(token);

        System.out.println("GET ALL STUDENTS status code: " + response.getStatusCode());

        assertEquals(200, response.getStatusCode());
        assertTrue(response.jsonPath().getBoolean("success"));
        assertFalse(response.jsonPath().getList("data.data").isEmpty());
        assertEquals(1, response.jsonPath().getInt("data.pagination.page"));
        assertEquals(10, response.jsonPath().getInt("data.pagination.limit"));
        assertTrue(response.jsonPath().getInt("data.pagination.total") > 0);
        assertEquals(nis, response.jsonPath().getString("data.data[0].nis"));
    }

    @Test
    public void testCreateStudentWithEmptyName() {
        JsonNode user = JsonDataReader.read("users.json").get("validUser");
        String password = user.get("password").asText();
        String email = TestDataGenerator.uniqueEmail();

        AuthRequest.register(user.get("nama").asText(), email, password);
        String token = AuthRequest.getToken(email, password);

        Response response = StudentRequest.createStudent(
                token, "", TestDataGenerator.uniqueNis(), "X-IPA-1", "IPA");

        System.out.println("CREATE STUDENT EMPTY NAME status code: " + response.getStatusCode());
        System.out.println(response.getBody().asPrettyString());

        assertEquals(400, response.getStatusCode());
        assertFalse(response.jsonPath().getBoolean("success"));
        assertTrue(response.jsonPath().getString("error").startsWith("Validasi gagal"));
    }
}
