package com.sicredi.test;

import com.sicredi.objects.response.ErrorsResponse;
import com.sicredi.services.ProductsService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class NegativeProductTest {

    private ProductsService productsService;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        productsService = new ProductsService();
    }

    @Test(groups = {"regression"})
    public void productNotFound(){

        Response response = productsService.productById(99999);

        response.then().log().body().statusCode(SC_NOT_FOUND);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Product with id '99999' not found", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void listProductsWithExpiredToken(){

        Response response = productsService.listProductsWithExpiredToken();

        response.then().log().body().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid/Expired Token!", error.getMessage());

    }


}
