package com.dummyjson.test;

import com.dummyjson.objects.response.UsersListResponse;
import com.dummyjson.services.UsersService;
import com.dummyjson.BaseTest;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;

public class UsersTest extends BaseTest {

    private UsersService usersService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.filters(new AllureRestAssured());
        usersService = new UsersService();
    }

    @Test(groups = {"smoke", "regression"})
    public void listUsers() {
        Response response = usersService.listUsers();

        response.then().log().body().statusCode(SC_OK);

        UsersListResponse usersListResponse = response.as(UsersListResponse.class);
        assertEquals(usersListResponse.getUsers().size(), 30);

    }

}
