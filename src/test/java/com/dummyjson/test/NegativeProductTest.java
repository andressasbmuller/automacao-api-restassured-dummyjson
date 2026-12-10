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
import static org.testng.AssertJUnit.assertTrue;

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
                {0, SC_NOT_FOUND, "Product with id '" + 0 + "' not found"},
                {-1, SC_NOT_FOUND, "Product with id '" + -1 + "' not found"},
                {99999, SC_NOT_FOUND, "Product with id '" + 99999 + "' not found"}
        };
    }
    @Test(dataProvider = "notFoundProductIds",groups = {"regression"})
    public void productNotFound(int invalidId, int expectedStatusCode, String expectedMessage){

        Response response = productsService.productById(invalidId);

        response.then().log().body().statusCode(expectedStatusCode);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), expectedMessage);

    }

    @Test(groups = {"regression"})
    public void listProductsWithExpiredToken(){

        Response response = productsService.listProductsWithExpiredToken();

        response.then().log().body().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid/Expired Token!", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void createProductWithMalformedJson() {
        String malformedJson = "{\"title\": , \"description\": \"Descrição válida\", \"price\": 50}";

        Response response = productsService.addProductRaw(malformedJson);

        response.then().log().body().statusCode(SC_BAD_REQUEST);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertTrue(error.getMessage().contains("is not valid JSON"));
    }

    @Test(groups = {"regression"})
    public void listProductsWithoutToken() {

        Response response = productsService.listProductsWithoutToken();

        response.then().log().body().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), "Access Token is required");

    }


}
