package com.dummyjson.services;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.utils.RequestSpec;
import io.restassured.response.Response;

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

}