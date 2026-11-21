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
    public void LoginWithValidCredentials() {

        LoginRequest payload = new LoginRequest("emilys", "emilyspass");
        Response response = loginService.loginWithValidCredentials(payload);
        response.then().log().body().statusCode(SC_OK);

        loginResponse = response.as(LoginResponse.class);
        assertEquals("emilys", loginResponse.getUsername());

    }

}