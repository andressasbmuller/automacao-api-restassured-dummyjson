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

    public Response realizarLoginComCredenciaisValidas() {
        LoginRequest payload = new LoginRequest("emilys", "emilyspass");
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComSenhaInvalida() {
        LoginRequest payload = new LoginRequest("emilys", "teste");
        return given()
                .contentType(ContentType.JSON)
                .baseUri(getProperty("baseUrl"))
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response naoDeveRealizarLoginComUsuarioInvalido() {
        LoginRequest payload = new LoginRequest("teste", "emilyspass");
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComCredenciaisInvalidas() {
        LoginRequest payload = new LoginRequest("teste", "teste");
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginSemCredenciais() {
        LoginRequest payload = new LoginRequest(" ", " ");
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public String gerarToken() {
        return realizarLoginComCredenciaisValidas()
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class)
                .getAccessToken();
    }
}