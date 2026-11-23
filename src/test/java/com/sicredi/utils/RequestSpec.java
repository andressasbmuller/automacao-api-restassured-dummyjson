package com.sicredi.utils;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.LoginResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static com.sicredi.services.LoginService.loginWithValidCredentials;

public class RequestSpec {

    public static RequestSpecification basicSpec() {
        return new RequestSpecBuilder()
                .setBaseUri("https://dummyjson.com")
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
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
