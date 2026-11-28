package org.example.requests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class StudentRequest {

    public static Response getCurrentUser(String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/auth/me");
    }

    public static Response createStudent(String token, String nama, String nis,
            String kelas, String jurusan) {
        Map<String, String> body = new HashMap<>();
        body.put("nama", nama);
        body.put("nis", nis);
        body.put("kelas", kelas);
        body.put("jurusan", jurusan);

        return given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/siswa");
    }

    public static Response getAllStudents(String token) {
        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/siswa");
    }
}