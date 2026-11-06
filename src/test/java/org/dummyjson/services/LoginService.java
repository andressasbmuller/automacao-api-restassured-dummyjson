package org.dummyjson.services;

import org.dummyjson.objects.request.LoginRequest;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class LoginService {

    public static final String LOGIN_ENDPOINT = "/auth/login";

    public Response realizarLogin(LoginRequest payload) {

        return given()
                .baseUri("https://dummyjson.com")
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComSenhaInvalida(String payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response naoDeveRealizarLoginComUsuarioInvalido(LoginRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginComCredenciaisInvalidas(LoginRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response naoDeveRealizarLoginSemCredenciais(LoginRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }


}