package com.dummyjson.test;

import com.dummyjson.BaseTest;
import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.objects.response.ErrorsResponse;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class NegativeLoginTest extends BaseTest{

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"emilys", "wrong_password", SC_BAD_REQUEST, "Invalid credentials"},
                {"nonexistent_user", "emilyspass", SC_BAD_REQUEST, "Invalid credentials"},
                {" ", " ", SC_BAD_REQUEST, "Invalid credentials"},
                {null, "emilyspass", SC_BAD_REQUEST, "Username and password required"},
                {"emilys", null, SC_BAD_REQUEST, "Username and password required"},
                {"", "", SC_BAD_REQUEST, "Username and password required"},
        };
    }

    @Test(dataProvider = "invalidLoginData",groups = {"regression"})
    public void shouldNotLoginWithInvalidData(String username, String password, int expectedStatus, String expectedMessage) {
        LoginRequest payload = new LoginRequest(username, password);

        Response response = loginService.login(payload);
        response.then().statusCode(expectedStatus);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), expectedMessage);

    }

    @Test(groups = {"regression"})
    public void shouldNotLoginWithMalformedJson() {
        String malformedJson = "\"{ \\\"username\\\": \\\"emilys\\\", \"";

        Response response = loginService.login(malformedJson);

        response.then().statusCode(SC_BAD_REQUEST);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertTrue(error.getMessage().contains("is not valid JSON"));
    }
}
