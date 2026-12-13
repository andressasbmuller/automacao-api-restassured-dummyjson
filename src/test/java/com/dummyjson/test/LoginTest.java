package com.dummyjson.test;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.objects.response.LoginResponse;
import com.dummyjson.services.LoginService;
import com.dummyjson.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;

public class LoginTest extends BaseTest {

    private LoginService loginService;
    private LoginResponse loginResponse;

    @BeforeClass(alwaysRun = true)
    public void setUp() {
        loginService = new LoginService();
    }

    @Test(groups = {"smoke", "regression"})
    public void LoginWithValidCredentials() {

        LoginRequest payload = new LoginRequest("emilys", "emilyspass");
        Response response = loginService.login(payload);
        response.then().log().body().statusCode(SC_OK);

        loginResponse = response.as(LoginResponse.class);
        assertEquals("emilys", loginResponse.getUsername());

    }

}