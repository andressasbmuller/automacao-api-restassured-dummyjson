package com.dummyjson.test;

import com.dummyjson.objects.request.ProductsRequest;
import com.dummyjson.objects.response.ProductsListResponse;
import com.dummyjson.objects.response.ProductsResponse;
import com.dummyjson.services.ProductsService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.*;

public class ProductsTest {

    private ProductsService productService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.filters(new AllureRestAssured());
        productService = new ProductsService();
    }

    @Test(groups = {"smoke", "regression"})
    public void productById() {

        Response response = productService.productById(1);

        response.then().log().body().statusCode(SC_OK);

        ProductsResponse product = response.as(ProductsResponse.class);
        assertNotNull(product.getId(), "Product ID should not be null");
    }

    @Test(groups = {"smoke", "regression"})
    public void listProductsWithAuthorization() {

        Response response = productService.listProductsWithAuthorization();

        response.then().log().body().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertTrue(productsList.getProducts().stream().allMatch(product -> product.getTitle() != null && !product.getTitle().isEmpty()), "All products should have a title");
        assertEquals(productsList.getProducts().size(), 30);
    }

    @Test(groups = {"smoke", "regression"})
    public void addProduct() {

        ProductsRequest payload = new ProductsRequest("Perfume Oil","Mega Discount, Impression of A...",13,8.4, 4.26,65,"Impression of Acqua Di Gio","fragrances","https://i.dummyjson.com/data/products/11/thumnail.jpg");

        Response response = productService.addProduct(payload);

        response.then().log().body().statusCode(SC_CREATED);
        ProductsResponse product = response.as(ProductsResponse.class);
        assertEquals(product.getTitle(), "Perfume Oil");
    }

    @Test(groups = {"smoke", "regression"})
    public void listProducts(){

        Response response = productService.listProducts();
        response.then().log().body().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertTrue(productsList.getProducts().stream().allMatch(product -> product.getTitle() != null && !product.getTitle().isEmpty()), "All products should have a title");
        assertEquals(productsList.getProducts().size(), 30);
    }

}