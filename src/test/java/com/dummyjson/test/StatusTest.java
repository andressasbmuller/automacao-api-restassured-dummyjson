package com.dummyjson.test;

import com.dummyjson.services.StatusService;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.AssertJUnit.assertEquals;

public class StatusTest {

    private StatusService statusService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        RestAssured.filters(new AllureRestAssured());
        statusService = new StatusService();
    }

    @Test(groups = {"smoke", "regression"})
    public void status() {
        Response response = statusService.status();

        response.then().log().body().statusCode(SC_OK);
        assertEquals(response.jsonPath().getString("status"), "ok");


    }
}
