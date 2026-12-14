package com.dummyjson.test;

import com.dummyjson.objects.response.UsersListResponse;
import com.dummyjson.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertEquals;

public class UsersTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void listUsers() {
        Response response = usersService.listUsers();

        response.then().statusCode(SC_OK);

        UsersListResponse usersListResponse = response.as(UsersListResponse.class);
        assertEquals(usersListResponse.getUsers().size(), 30);

    }

}
