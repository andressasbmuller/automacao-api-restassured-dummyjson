package com.sicredi.services;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.LoginResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static java.lang.System.getProperty;

public class LoginService {

    public static final String LOGIN_ENDPOINT = "/auth/login";

    public Response realizarLoginComCredenciaisValidas(Map<String, Object> payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComSenhaInvalida(Map<String, Object> payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .contentType(ContentType.JSON)
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response naoDeveRealizarLoginComUsuarioInvalido(Map<String, Object> payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComCredenciaisInvalidas(Map<String, Object> payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginSemCredenciais(Map<String, Object> payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public String gerarToken() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "emilys");
        payload.put("password", "emilyspass");

        return realizarLoginComCredenciaisValidas(payload)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class)
                .getAccessToken();
    }
}