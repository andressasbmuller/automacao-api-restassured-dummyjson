package com.dummyjson.services;

import com.dummyjson.objects.request.LoginRequest;
import com.dummyjson.utils.ConfigReader;
import com.dummyjson.utils.RequestSpec;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthService {

        private static String token;

        public static synchronized String getToken() {
            if (token == null) {

                LoginRequest payload = new LoginRequest(
                        ConfigReader.get("auth.username"),
                        ConfigReader.get("auth.password")
                );

                Response response = given()
                        .spec(RequestSpec.basicSpec())
                        .contentType(ContentType.JSON)
                        .body(payload)
                        .when()
                        .post(LoginService.LOGIN_ENDPOINT);

                token = response.jsonPath().getString("accessToken");
                if (token == null) {
                    token = response.jsonPath().getString("token");
                }
            }
            return token;
        }
    }

