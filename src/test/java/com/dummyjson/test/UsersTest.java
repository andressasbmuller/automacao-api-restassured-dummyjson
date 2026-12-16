package com.dummyjson.test;

import com.dummyjson.BaseTest;
import com.dummyjson.objects.response.UsersListResponse;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class UsersTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void listUsers() {
        Response response = usersService.listUsers();

        response.then().statusCode(SC_OK);

        UsersListResponse usersList = response.as(UsersListResponse.class);
        assertFalse(usersList.getUsers().isEmpty(), "Users list should not be empty");
        assertTrue(usersList.getUsers().stream().allMatch(user -> user.getId() != null && user.getId() > 0 &&
                user.getFirstName() != null && !user.getFirstName().isEmpty() &&
                user.getEmail() != null && !user.getEmail().isEmpty()), "All users should have valid id, firstName, and email");

    }

}
