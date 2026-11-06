package org.dummyjson.services;

import com.api.specs.RequestSpec;
import io.restassured.response.Response;
import org.dummyjson.objects.request.ProductsRequest;

import static io.restassured.RestAssured.given;


public class ProductService {

    private static final String PRODUCT_ENDPOINT = "/auth/products";

    public Response adicionarProduct(ProductsRequest payload) {
        return given()
                .baseUri("https://dummyjson.com")
                .body(payload)
                .header("Authorization", "Bearer " + getToken())
                .when()
                .post(PRODUCT_ENDPOINT + "/add");
    }

    public Response buscarProductPorId(int id) {
        return given()
                .baseUri("https://dummyjson.com")
                .pathParam("id", id)
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(PRODUCT_ENDPOINT + "/{id}");
    }

    public Response listarProdutos() {
        return given()
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer " + getToken())
                .when()
                .get(PRODUCT_ENDPOINT);
    }

}