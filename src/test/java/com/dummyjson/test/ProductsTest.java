package com.dummyjson.test;

import com.dummyjson.objects.request.ProductsRequest;
import com.dummyjson.objects.response.ProductsListResponse;
import com.dummyjson.objects.response.ProductsResponse;
import com.dummyjson.BaseTest;
import com.dummyjson.services.AuthService;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.*;

public class ProductsTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void productById() {

        Response response = productsService.productById(1);

        response.then().statusCode(SC_OK);

        ProductsResponse product = response.as(ProductsResponse.class);
        assertEquals(product.getId(), 1);
    }

    @Test(groups = {"smoke", "regression"})
    public void listProductsWithAuthorization() {

        Response response = productsService.listProducts(AuthService.getToken());

        response.then().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertTrue(productsList.getProducts().stream().allMatch(product -> product.getTitle() != null && !product.getTitle().isEmpty()), "All products should have a title");

    }

    @Test(groups = {"smoke", "regression"})
    public void addProduct() {

        ProductsRequest payload = new ProductsRequest("Perfume Oil","Mega Discount, Impression of A...",13,8.4, 4.26,65,"Impression of Acqua Di Gio","fragrances","https://i.dummyjson.com/data/products/11/thumnail.jpg");

        Response response = productsService.addProduct(payload);

        response.then().statusCode(SC_CREATED);
        ProductsResponse product = response.as(ProductsResponse.class);
        assertEquals(product.getTitle(), "Perfume Oil");
    }

    @Test(groups = {"smoke", "regression"})
    public void listProducts(){

        Response response = productsService.listProducts();
        response.then().statusCode(SC_OK);

        ProductsListResponse productsList = response.as(ProductsListResponse.class);
        assertTrue(productsList.getProducts().stream().allMatch(product -> product.getTitle() != null && !product.getTitle().isEmpty()), "All products should have a title");
        assertEquals(productsList.getProducts().size(), 30);
    }

}