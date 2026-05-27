package com.automation.utils;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiConfig {

    public static void setup() {

        RestAssured.baseURI =
                "https://reqres.in/api";

    }

    public static RequestSpecification requestSpec() {

        return RestAssured
                .given()
                .header("x-api-key", "reqres-free-v1")
                .header("Accept", "application/json")
                .contentType("application/json");

    }

}