package com.dummyjson.test;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.objects.response.ErrorsResponse;
import com.dummyjson.services.LoginService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class NegativeLoginTest {

    private LoginService loginService;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.filters(new AllureRestAssured());
        loginService = new LoginService();
    }

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][]{
                {"emilys", "senha_incorreta", SC_BAD_REQUEST, "Invalid credentials"},
                {"usuario_inexistente", "emilyspass", SC_BAD_REQUEST, "Invalid credentials"},
                {" ", " ", SC_BAD_REQUEST, "Invalid credentials"},
                {null, "emilyspass", SC_BAD_REQUEST, "Username and password required"},
                {"emilys", null, SC_BAD_REQUEST, "Username and password required"}
        };
    }

    @Test(dataProvider = "invalidLoginData",groups = {"regression"})
    public void shouldNotLoginWithInvalidData(String username, String password, int expectedStatus, String expectedMessage) {
        LoginRequest payload = new LoginRequest(username, password);

        Response response = loginService.login(payload);
        response.then().log().body().statusCode(expectedStatus);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals(error.getMessage(), expectedMessage);

    }

    @Test(groups = {"regression"})
    public void createLoginWithMalformedJson() {
        String malformedJson = "\"{ \\\"username\\\": \\\"emilys\\\", \"";

        Response response = loginService.loginRaw(malformedJson);

        response.then().log().body().statusCode(SC_BAD_REQUEST);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertTrue(error.getMessage().contains("is not valid JSON"));
    }

    @Test(groups = {"regression"})
    public void createLoginWithMalformedJson() {
        String malformedJson = "\"{ \\\"username\\\": \\\"emilys\\\", \"";

        Response response = loginService.loginRaw(malformedJson);

        response.then().log().body().statusCode(SC_BAD_REQUEST);
        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertTrue(error.getMessage().contains("is not valid JSON"));
    }
}
