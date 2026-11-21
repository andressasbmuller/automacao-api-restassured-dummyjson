package com.sicredi.services;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.LoginResponse;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class LoginService {

    public static final String LOGIN_ENDPOINT = "/auth/login";

    public static Response realizarLoginComCredenciaisValidas(LoginRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComSenhaInvalida(LoginRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .contentType(ContentType.JSON)
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response naoDeveRealizarLoginComUsuarioInvalido(LoginRequest payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComCredenciaisInvalidas(LoginRequest payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginSemCredenciais(LoginRequest payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public static String gerarToken() {

        LoginRequest payload = new LoginRequest("emilys", "emilyspass");

        return realizarLoginComCredenciaisValidas(payload)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class)
                .getAccessToken();
    }

    public static String gerarTokenInvalido() {

        LoginRequest payload = new LoginRequest("emilys", "senha_invalida");

        return realizarLoginComCredenciaisValidas(payload)
                .then()
                .statusCode(403)
                .extract()
                .as(LoginResponse.class)
                .getAccessToken();
    }
}