package com.sicredi.test;

import com.sicredi.objects.request.ProductsRequest;
import com.sicredi.objects.response.ProductsResponse;
import com.sicredi.services.ProductsService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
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
    }

    @Test
    public void listarProdutosComAutorizacao() {
        Response response = productService.listarProdutosComAutorizacao();
        response.then().statusCode(SC_OK);
        response.then().log().body();
    }

    @Test
    public void adicionarProduct() {
        ProductsRequest payload = new ProductsRequest();
        payload.setTitle("Perfume Oil");
        payload.setDescription("Mega Discount, Impression of A...");
        payload.setPrice(13);
        payload.setDiscountPercentage(8.4);
        payload.setRating(4.26);
        payload.setStock(65);
        payload.setBrand("Impression of Acqua Di Gio");
        payload.setCategory("fragrances");
        payload.setThumbnail("https://i.dummyjson.com/data/products/11/thumbnail.jpg");

        Response response = productService.adicionarProduct(payload);

        response.then().statusCode(SC_CREATED);
        response.then().log().body();
    }

}