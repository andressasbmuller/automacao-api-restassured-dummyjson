package com.sicredi.services;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import com.sicredi.objects.request.ProductsRequest;

import static io.restassured.RestAssured.given;


public class ProductsService {

    private static final String PRODUCT_ENDPOINT = "/products";
    private static final String AUTH_PRODUCT_ENDPOINT = "/auth/products";
    private final LoginService loginService = new LoginService();

    public Response adicionarProduct(ProductsRequest payload) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .body(payload)
                .when()
                .post(PRODUCT_ENDPOINT + "/add");
    }

    public Response buscarProductPorId(int id) {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .pathParam("id", id)
                .when()
                .get(PRODUCT_ENDPOINT + "/{id}");
    }

    public Response listarProducts(){
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .when()
                .get(PRODUCT_ENDPOINT);
    }

    public Response listarProdutosSemAutorizacao() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer" + loginService.gerarTokenInvalido())
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }


    public Response listarProdutosComAutorizacao() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer " + loginService.gerarToken())
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

    public Response listarProdutosComTokenExpirado() {
        return given()
                .contentType(ContentType.JSON)
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer token_expirado")
                .when()
                .get(AUTH_PRODUCT_ENDPOINT);
    }

}