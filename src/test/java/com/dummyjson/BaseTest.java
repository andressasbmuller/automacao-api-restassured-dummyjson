package com.dummyjson;

import io.restassured.RestAssured;
import io.qameta.allure.restassured.AllureRestAssured;
import org.testng.annotations.BeforeSuite;


public class BaseTest {

     @BeforeSuite(alwaysRun = true)
     public  void setUp() {
          RestAssured.filters(new AllureRestAssured());

     }

}
