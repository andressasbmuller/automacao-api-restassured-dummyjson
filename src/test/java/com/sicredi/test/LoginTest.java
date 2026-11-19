package com.sicredi.test;

import com.sicredi.objects.response.LoginResponse;
import com.sicredi.services.LoginService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;


public class LoginTest {

    private LoginService loginService;
    private LoginResponse loginResponse;

    @BeforeMethod
    public void setUp() {
        loginService = new LoginService();
    }

    @Test
    public void deveRealizarLoginComSucesso() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "emilys");
        payload.put("password", "emilyspass");

        Response response = loginService.realizarLoginComCredenciaisValidas(payload);
        response.then().statusCode(SC_OK);
        response.then().log().body();

        loginResponse = response.as(LoginResponse.class);
        assertNotNull(loginResponse.getAccessToken(), "O token não pode ser nulo");
        assertEquals("emilys", loginResponse.getUsername());

    }

}