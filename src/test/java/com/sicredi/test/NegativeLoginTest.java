package com.sicredi.test;

import com.sicredi.objects.request.LoginRequest;
import com.sicredi.objects.response.ErrorsResponse;
import com.sicredi.services.LoginService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class NegativeLoginTest {

    private LoginService loginService;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        loginService = new LoginService();
    }

    @Test(groups = {"regression"})
    public void naoDeveRealizarLoginComSenhaInvalida() {
        LoginRequest payload = new LoginRequest("emilys", "teste");
        Response response = loginService.naoDeveRealizarLoginComSenhaInvalida(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void naoDeveRealizarLoginComUsuarioInvalido() {
        LoginRequest payload = new LoginRequest("teste", "emilyspass");

        Response response = loginService.naoDeveRealizarLoginComUsuarioInvalido(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void naoDeveRealizarLoginComCredenciaisInvalidas() {
        LoginRequest payload = new LoginRequest("teste", "teste");

        Response response = loginService.naoDeveRealizarLoginComCredenciaisInvalidas(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }

    @Test(groups = {"regression"})
    public void naoDeveRealizarLoginSemCredenciais() {
        LoginRequest payload = new LoginRequest(" ", " ");

        Response response = loginService.naoDeveRealizarLoginSemCredenciais(payload);
        response.then().statusCode(SC_BAD_REQUEST);
        response.then().log().body();

        ErrorsResponse error = response.as(ErrorsResponse.class);
        assertNotNull(error, "A resposta de erro não pode ser nula");
        assertEquals("Invalid credentials", error.getMessage());

    }
}
