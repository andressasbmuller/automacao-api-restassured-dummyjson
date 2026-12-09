package com.dummyjson.test;

import com.dummyjson.objects.response.ErrorsResponse;
import com.dummyjson.services.ProductsService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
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

    @DataProvider(name = "notFoundProductIds")
    public Object[][] provideProductIds() {
        return new Object[][]{
                {0},
                {-1},
                {99999}
        };
    }
    @Test(dataProvider = "notFoundProductIds",groups = {"regression"})
    public void productNotFound(int invalidId){

        Response response = productsService.productById(invalidId);

        response.then().log().body().statusCode(SC_NOT_FOUND);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), "Product with id '" + invalidId + "' not found");

    }

    @Test(groups = {"regression"})
    public void listProductsWithExpiredToken(){

        Response response = productsService.listProductsWithExpiredToken();

        response.then().log().body().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid/Expired Token!", error.getMessage());

    }


}
