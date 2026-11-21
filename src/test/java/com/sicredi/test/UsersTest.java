package com.sicredi.test;

import com.sicredi.objects.response.UsersListResponse;
import com.sicredi.services.UsersService;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class UsersTest {

    private UsersService usersService;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        usersService = new UsersService();
    }

    @Test(groups = {"smoke", "regression"})
    public void listUsers() {
        Response response = usersService.listUsers();

        response.then().statusCode(SC_OK);
        response.then().log().body();

        UsersListResponse usersListResponse = response.as(UsersListResponse.class);
        assertEquals(usersListResponse.getUsers().size(), 30);

    }

}
