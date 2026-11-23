package com.sicredi.test;

import com.sicredi.objects.response.UsersListResponse;
import com.sicredi.services.UsersService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;

public class UsersTest {

    private UsersService usersService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.filters(new AllureRestAssured());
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
