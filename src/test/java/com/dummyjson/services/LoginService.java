package com.dummyjson.services;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.utils.RequestSpec;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class LoginService {

    public static final String LOGIN_ENDPOINT = "/auth/login";

    public Response login(LoginRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .body(payload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

    public Response loginRaw(String rawPayload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .body(rawPayload)
                .when()
                .post(LOGIN_ENDPOINT);
    }

}