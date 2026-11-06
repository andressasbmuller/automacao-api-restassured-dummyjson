package org.dummyjson.services;

import com.api.specs.RequestSpec;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;


public class StatusService {

    private static final String STATUS_ENDPOINT = "/test";


    public Response buscarStatus() {
        return given()
                .baseUri("https://dummyjson.com")
                .when()
                .get(STATUS_ENDPOINT);
    }
}