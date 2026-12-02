package com.sicredi.services;

import com.sicredi.utils.RequestSpec;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class UsersService {

    private static final String USERS_ENDPOINT = "/users";

    public Response listUsers() {
        return given()
                .spec(RequestSpec.basicSpec())
                .when()
                .get(USERS_ENDPOINT);
    }

}
