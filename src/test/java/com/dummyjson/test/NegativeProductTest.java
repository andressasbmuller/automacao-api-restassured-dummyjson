package com.dummyjson.test;

import com.dummyjson.objects.response.ErrorsResponse;
import com.dummyjson.services.ProductsService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;

public class NegativeProductTest {

    private ProductsService productsService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.filters(new AllureRestAssured());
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
