package com.dummyjson.test;

import com.dummyjson.BaseTest;
import com.dummyjson.objects.response.ErrorsResponse;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NegativeProductTest extends BaseTest {

    @DataProvider(name = "notFoundProductIds")
    public Object[][] notFoundProductIds() {
        return new Object[][]{
                {0, SC_NOT_FOUND, "Product with id '" + 0 + "' not found"},
                {-1, SC_NOT_FOUND, "Product with id '" + -1 + "' not found"},
                {99999, SC_NOT_FOUND, "Product with id '" + 99999 + "' not found"}
        };
    }
    @Test(dataProvider = "notFoundProductIds", groups = {"regression"})
    public void productNotFound(int invalidId, int expectedStatusCode, String expectedMessage){

        Response response = productsService.productById(invalidId);

        response.then().statusCode(expectedStatusCode);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), expectedMessage);

    }

    @Test(groups = {"regression"})
    public void listProductsWithExpiredToken(){

        Response response = productsService.listProducts("expired_token");

        response.then().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), "Invalid/Expired Token!");

    }

    @Test(groups = {"regression"})
    public void shouldNotCreateProductWithMalformedJson() {
        String malformedJson = "{\"title\": , \"description\": \"description\", \"price\": 50}";

        Response response = productsService.addProduct(malformedJson);

        response.then().statusCode(SC_BAD_REQUEST);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertTrue(error.getMessage().contains("is not valid JSON"));
    }

    @Test(groups = {"regression"})
    public void listProductsWithoutToken() {

        Response response = productsService.listProductsWithoutToken();

        response.then().statusCode(SC_UNAUTHORIZED);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), "Access Token is required");

    }


}
