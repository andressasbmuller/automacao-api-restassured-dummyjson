package com.dummyjson.test;

import com.dummyjson.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.AssertJUnit.assertEquals;

public class StatusTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    public void status() {
        Response response = statusService.status();

        response.then().statusCode(SC_OK);
        assertEquals(response.jsonPath().getString("status"), "ok");


    }
}
