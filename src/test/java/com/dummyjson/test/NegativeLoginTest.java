package com.dummyjson.test;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.objects.response.ErrorsResponse;
import com.dummyjson.services.LoginService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;

public class NegativeLoginTest {

    private LoginService loginService;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.filters(new AllureRestAssured());
        loginService = new LoginService();
    }

    @Test(groups = {"regression"})
    public void invalidCredentials() {
        LoginRequest payload = new LoginRequest("teste", "teste");

        Response response = loginService.login(payload);
        response.then().log().body().statusCode(SC_BAD_REQUEST);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void withoutCredentials() {
        LoginRequest payload = new LoginRequest(" ", " ");

        Response response = loginService.login  (payload);
        response.then().log().body().statusCode(SC_BAD_REQUEST);

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid credentials", error.getMessage());

    }
}
