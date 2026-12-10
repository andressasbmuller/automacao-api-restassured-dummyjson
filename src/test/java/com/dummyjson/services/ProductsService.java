package com.dummyjson.services;

import com.dummyjson.utils.RequestSpec;
import io.restassured.response.Response;
import com.dummyjson.objects.request.ProductsRequest;

import static io.restassured.RestAssured.given;


public class ProductsService {

    private static final String PRODUCT_ENDPOINT = "/products";
    private static final String AUTH_PRODUCT_ENDPOINT = "/auth/products";

    public Response addProduct(ProductsRequest payload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .body(payload)
                .when()
                .post(PRODUCT_ENDPOINT + "/add");
    }

    public Response productById(int id) {
        return given()
                .spec(RequestSpec.basicSpec())
                .pathParam("id", id)
                .when()
                .get(PRODUCT_ENDPOINT + "/{id}");
    }

    public Response listProducts(){
        return given()
                .spec(RequestSpec.basicSpec())
                .when()
                .get(PRODUCT_ENDPOINT);
    }

    public Response listProductsWithAuthorization() {
        return given()
                .spec(RequestSpec.basicSpec())
                .header("Authorization", "Bearer " + AuthService.getToken())
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

    public Response listProductsWithExpiredToken() {
        return given()
                .spec(RequestSpec.basicSpec())
                .header("Authorization", "Bearer expired_token")
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

    public Response addProductRaw(String rawPayload) {
        return given()
                .spec(RequestSpec.basicSpec())
                .body(rawPayload)
                .when()
                .post(PRODUCT_ENDPOINT);
    }

    public Response listProductsWithoutToken() {
        return given()
                .spec(RequestSpec.basicSpec())
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

}