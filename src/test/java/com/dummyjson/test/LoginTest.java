package com.dummyjson.test;

import com.dummyjson.BaseTest;
import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.objects.response.LoginResponse;
import com.dummyjson.utils.ConfigReader;
import io.restassured.response.Response;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.*;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @DataProvider(name = "login")
    public Object[][] login() {
        return new Object[][]{
                {ConfigReader.get("auth.username"), ConfigReader.get("auth.password")}
        };
    }
    @Test(dataProvider = "login", groups = {"smoke", "regression"})
    public void login(String username, String password) {

        LoginRequest payload = new LoginRequest(username, password);
        Response response = loginService.login(payload);
        response.then().statusCode(SC_OK);

        LoginResponse login = response.as(LoginResponse.class);
        assertNotNull(login.getAccessToken(), "Token should not be null");
        assertFalse(login.getAccessToken().isEmpty(), "Token should not be empty");
        assertTrue(login.getId() != null && login.getId() > 0 &&
                login.getUsername() != null && login.getUsername().equals(username) &&
                login.getEmail() != null && !login.getEmail().isEmpty() &&
                login.getFirstName() != null && !login.getFirstName().isEmpty() &&
                login.getLastName() != null && !login.getLastName().isEmpty()&&
                login.getGender() != null && !login.getGender().isEmpty(), "User details should not be empty or null");
    }

}