package com.sicredi.test;

import com.sicredi.services.UsersService;
import io.restassured.response.Response;
import com.sicredi.objects.response.UsersListResponse;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class UsersTest {

    private UsersService usersService;

    @BeforeMethod
    public void setup() {
        usersService = new UsersService();
    }

    @Test(description = "Buscar usuários")
    public void buscarUsuarios() {
        Response response = usersService.buscarUsers();

        response.then().statusCode(SC_OK);
        response.then().log().body();

        assertNotNull(response.jsonPath().getList("users"), "A lista de users não pode ser nula");
        assertEquals(response.jsonPath().getList("users").size(), 30);

    }

}
