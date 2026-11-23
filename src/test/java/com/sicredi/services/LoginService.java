package com.sicredi.services;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.LoginResponse;
import com.sicredi.utils.RequestSpec;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class LoginService {

    public static final String LOGIN_ENDPOINT = "/auth/login";

    public static Response loginWithValidCredentials(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response invalidPasswordLogin(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response loginWithInvalidUser(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response loginWithInvalidCredencials(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }
    public Response loginWithoutCredencials(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .log().all()
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public static String token() {

        LoginRequest payload = new LoginRequest("emilys", "emilyspass");

        return loginWithValidCredentials(payload)
                .then()
                .statusCode(200)
                .extract()
                .as(LoginResponse.class)
                .getAccessToken();
    }

}