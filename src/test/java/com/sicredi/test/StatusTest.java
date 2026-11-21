package com.sicredi.test;

import com.sicredi.objects.response.StatusResponse;
import com.sicredi.services.StatusService;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.apache.http.HttpStatus.SC_OK;
import static org.testng.Assert.assertNotNull;
import static org.testng.AssertJUnit.assertEquals;

public class StatusTest {

    private StatusService statusService;

    @BeforeMethod(alwaysRun = true)
    public void setup() {
        statusService = new StatusService();
    }

    @Test(groups = {"smoke", "regression"})
    public void buscarStatus() {
        Response response = statusService.buscarStatus();

        response.then().statusCode(SC_OK);
        response.then().log().body();
        assertNotNull(response.jsonPath().getString("status"), "O status não pode ser nulo");
        assertEquals(response.jsonPath().getString("status"), "ok");


    }
}
