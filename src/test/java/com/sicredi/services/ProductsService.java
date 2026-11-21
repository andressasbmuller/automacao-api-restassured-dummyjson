package com.sicredi.services;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import com.sicredi.objects.request.ProductsRequest;

import static io.restassured.RestAssured.given;


public class ProductsService {

    private static final String PRODUCT_ENDPOINT = "/products";
    private static final String AUTH_PRODUCT_ENDPOINT = "/auth/products";
    private final LoginService loginService = new LoginService();

    public Response addProduct(ProductsRequest payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .body(payload)
                .when()
                .post(PRODUCT_ENDPOINT + "/add");
    }

    public Response productById(int id) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .pathParam("id", id)
                .when()
                .get(PRODUCT_ENDPOINT + "/{id}");
    }

    public Response listProducts(){
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .when()
                .get(PRODUCT_ENDPOINT);
    }

    public Response listProductsWithAuthorization() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer " + loginService.token())
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

    public Response listProductsWithExpiredToken() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer expired_token")
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

}