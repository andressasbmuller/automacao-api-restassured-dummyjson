package com.dummyjson.test;

import com.dummyjson.services.StatusService;
import com.dummyjson.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.AssertJUnit.assertEquals;

public class StatusTest extends BaseTest {

    private StatusService statusService;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        statusService = new StatusService();
    }

    @Test(groups = {"smoke", "regression"})
    public void status() {
        Response response = statusService.status();

        response.then().log().body().statusCode(SC_OK);
        assertEquals(response.jsonPath().getString("status"), "ok");


    }
}
