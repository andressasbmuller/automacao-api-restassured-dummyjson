package com.sicredi.test;


import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.LoginResponse;
import com.sicredi.services.LoginService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;


public class LoginTest {

    private LoginService loginService;
    private LoginResponse loginResponse;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        loginService = new LoginService();
    }

    @Test(groups = {"smoke", "regression"})
    public void deveRealizarLoginComSucesso() {

        LoginRequest payload = new LoginRequest("emilys", "emilyspass");
        Response response = loginService.realizarLoginComCredenciaisValidas(payload);
        response.then().log().body().statusCode(SC_OK);

        loginResponse = response.as(LoginResponse.class);
        assertNotNull(loginResponse.getAccessToken(), "O token não pode ser nulo");
        assertEquals("emilys", loginResponse.getUsername());

    }

}