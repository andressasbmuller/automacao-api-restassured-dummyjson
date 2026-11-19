package com.sicredi.test;

import com.sicredi.objects.response.ErrorsResponse;
import com.sicredi.objects.response.LoginResponse;
import com.sicredi.services.LoginService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class NegativeLoginTest {

    private LoginService loginService;

    @BeforeMethod
    public void setUp() {
        loginService = new LoginService();
    }

    @Test
    public void naoDeveRealizarLoginComSenhaInvalida() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "emilys");
        payload.put("password", "teste");

        Response response = loginService.naoDeveRealizarLoginComSenhaInvalida(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test
    public void naoDeveRealizarLoginComUsuarioInvalido() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "teste");
        payload.put("password", "emilyspass");

        Response response = loginService.naoDeveRealizarLoginComUsuarioInvalido(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test
    public void naoDeveRealizarLoginComCredenciaisInvalidas() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", "teste");
        payload.put("password", "teste");

        Response response = loginService.naoDeveRealizarLoginComCredenciaisInvalidas(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test
    public void naoDeveRealizarLoginSemCredenciais() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("username", " ");
        payload.put("password", " ");

        Response response = loginService.naoDeveRealizarLoginSemCredenciais(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }
}
