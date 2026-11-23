package com.sicredi.test;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.ErrorsResponse;
import com.sicredi.services.LoginService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class NegativeLoginTest {

    private LoginService loginService;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        RestAssured.filters(new AllureRestAssured());
        loginService = new LoginService();
    }

    @Test(groups = {"regression"})
    public void invalidPasswordLogin() {
        LoginRequest payload = new LoginRequest("emilys", "teste");
        Response response = loginService.invalidPasswordLogin(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void loginWithInvalidUser() {
        LoginRequest payload = new LoginRequest("teste", "emilyspass");

        Response response = loginService.loginWithInvalidUser(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void loginWithInvalidCredencials() {
        LoginRequest payload = new LoginRequest("teste", "teste");

        Response response = loginService.loginWithInvalidCredencials(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void loginWithoutCredencials() {
        LoginRequest payload = new LoginRequest(" ", " ");

        Response response = loginService.loginWithoutCredencials(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertEquals("Invalid credentials", error.getMessage());

    }
}
