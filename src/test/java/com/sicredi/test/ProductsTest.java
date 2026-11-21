package com.sicredi.test;

import com.sicredi.objects.request.ProductsRequest;
import com.sicredi.objects.response.ProductsListResponse;
import com.sicredi.objects.response.ProductsResponse;
import com.sicredi.services.ProductsService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertNotNull;

public class ProductsTest {

    private ProductsService productService;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        productService = new ProductsService();
    }

    @Test(groups = {"smoke", "regression"})
    public void buscarProductPorId() {
        Response response = productService.buscarProductPorId(1);
        response.then().log().body().statusCode(SC_OK);
        ProductsResponse product = response.as(ProductsResponse.class);

        assertEquals(product.getId(), 1);
        assertNotNull(product.getTitle());
    }

    @Test(groups = {"smoke", "regression"})
    public void listarProdutosComAutorizacao() {
        Response response = productService.listarProdutosComAutorizacao();
        response.then().log().body().statusCode(SC_OK);
        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertNotNull(productsList.getProducts().toString(), "A lista de produtos não pode ser nula");
        assertEquals(productsList.getProducts().size(), 30);

    }

    @Test(groups = {"smoke", "regression"})
    public void adicionarProduct() {
        ProductsRequest payload = new ProductsRequest("Perfume Oil","Mega Discount, Impression of A...",13,8.4, 4.26,65,"Impression of Acqua Di Gio","fragrances","https://i.dummyjson.com/data/products/11/thumnail.jpg");

        Response response = productService.adicionarProduct(payload);

        response.then().log().body().statusCode(SC_CREATED);
        ProductsResponse product = response.as(ProductsResponse.class);
        assertNotNull(product.getId().toString(), "O ID do produto não pode ser nulo");
        assertEquals(product.getTitle(), "Perfume Oil", "O título do produto está incorreto");
    }

    @Test(groups = {"smoke", "regression"})
    public void listarProducts(){

        Response response = productService.listarProducts();
        response.then().log().body().statusCode(SC_OK);
        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertNotNull(productsList.getProducts().toString(), "A lista de produtos não pode ser nula");
        assertEquals(productsList.getProducts().size(), 30);
    }

}