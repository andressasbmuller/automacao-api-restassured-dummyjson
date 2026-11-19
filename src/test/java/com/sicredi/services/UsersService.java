package com.sicredi.services;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static java.lang.System.getProperty;


public class UsersService {

    private static final String USERS_ENDPOINT = "/users";

    public Response buscarUsers() {
        return given()
                .baseUri("https://dummyjson.com")
                .when()
                .get(USERS_ENDPOINT);
    }

}
