package com.sicredi.test;

import com.sicredi.services.StatusService;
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

        response.then().statusCode(SC_OK);
        response.then().log().body();
        assertEquals(response.jsonPath().getString("status"), "ok");


    }
}
