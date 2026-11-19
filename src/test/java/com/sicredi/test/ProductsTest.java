package com.sicredi.test;

import com.sicredi.objects.request.ProductsRequest;
import com.sicredi.objects.response.ProductsResponse;
import com.sicredi.services.ProductsService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.notNullValue;
import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;

public class ProductsTest {

    private ProductsService productService;

    @BeforeMethod
    public void setup() {
        productService = new ProductsService();
    }

    @Test
    public void buscarProductPorId() {
        Response response = productService.buscarProductPorId(1);
        response.then().statusCode(SC_OK);
        ProductsResponse product = response.as(ProductsResponse.class);

        assertEquals(product.getId(), 1);
        assertNotNull(product.getTitle());
    }

    @Test
    public void listarProdutosSemAutorizacao() {
        Response response = productService.listarProdutosSemAutorizacao();
        response.then().statusCode(SC_OK);
        response.then().log().body();
        assertNotNull(response.jsonPath().getList("products").toString(), "A lista de produtos não pode ser nula");
        assertEquals(response.jsonPath().getList("products").size(), 30);
    }

    @Test
    public void listarProdutosComAutorizacao() {
        Response response = productService.listarProdutosComAutorizacao();
        response.then().statusCode(SC_OK);
        response.then().log().body();
        assertNotNull(response.jsonPath().getList("products").toString(), "A lista de produtos não pode ser nula");
        assertEquals(response.jsonPath().getList("products").size(), 30);

    }

    @Test
    public void adicionarProduct() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("title", "Perfume Oil");
        payload.put("description", "Mega Discount, Impression of A...");
        payload.put("price", 13);
        payload.put("discountPercentage", 8.4);
        payload.put("rating", 4.26);
        payload.put("stock", 65);
        payload.put("brand", "Impression of Acqua Di Gio");
        payload.put("category", "fragrances");
        payload.put("thumbnail", "https://i.dummyjson.com/data/products/11/thumbnail.jpg");

        Response response = productService.adicionarProduct(payload);

        response.then().statusCode(SC_CREATED);
        response.then().log().body();
        assertNotNull(String.valueOf(response.jsonPath().getInt("id")), "O id não pode ser nulo");
        assertEquals(response.jsonPath().getString("title"), "Perfume Oil");
    }

}