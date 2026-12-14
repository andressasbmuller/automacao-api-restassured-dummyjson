package com.dummyjson;

import com.dummyjson.services.*;
import io.restassured.RestAssured;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {

     protected LoginService loginService;
     protected ProductsService productsService;
     protected UsersService usersService;
     protected StatusService statusService;

     @BeforeSuite(alwaysRun = true)
     public void setUpSuite() {
          RestAssured.filters(
                  new AllureRestAssured(),
                  new RequestLoggingFilter(),
                  new ResponseLoggingFilter()
          );
          AuthService.getToken();
     }

     @BeforeClass(alwaysRun = true)
     public void setUpServices() {
          loginService = new LoginService();
          productsService = new ProductsService();
          usersService = new UsersService();
          statusService = new StatusService();
     }

     @AfterSuite(alwaysRun = true)
     public void tearDownSuite() {
          RestAssured.reset();
     }

}
