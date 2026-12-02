package com.dummyjson.services;

import com.dummyjson.utils.RequestSpec;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;


public class StatusService {

    private static final String STATUS_ENDPOINT = "/test";

    public Response status() {
        return given()
                .spec(RequestSpec.basicSpec())
                .when()
                .get(STATUS_ENDPOINT);
    }
}