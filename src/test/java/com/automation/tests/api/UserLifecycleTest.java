package com.automation.tests.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserLifecycleTest {

    @BeforeClass
    public void setup() {

        RestAssured.baseURI =
                "https://jsonplaceholder.typicode.com";

    }

    @Test(priority = 1)
    public void createUserTest() {

        String requestBody = """
                {
                    "name": "Test Buyer",
                    "job": "QA Engineer"
                }
                """;

        Response response =

                RestAssured
                        .given()
                        .contentType("application/json")
                        .body(requestBody)

                        .when()
                        .post("/users");

        response.then().statusCode(201);

        int id = response.jsonPath().getInt("id");

        System.out.println(
                "Created User ID: " + id
        );

        Assert.assertTrue(id > 0);

    }

    @Test(priority = 2)
    public void getUserTest() {

        Response response =

                RestAssured
                        .given()

                        .when()
                        .get("/users/1");

        response.then().statusCode(200);

        String email = response
                .jsonPath()
                .getString("email");

        System.out.println(
                "Fetched Email: " + email
        );

        Assert.assertTrue(
                email.contains("@")
        );

    }

    @Test(priority = 3)
    public void updateUserTest() {

        String requestBody = """
                {
                    "name": "Test Buyer",
                    "job": "Senior QA"
                }
                """;

        Response response =

                RestAssured
                        .given()
                        .contentType("application/json")
                        .body(requestBody)

                        .when()
                        .put("/users/1");

        response.then().statusCode(200);

        String updatedJob = response
                .jsonPath()
                .getString("job");

        System.out.println(
                "Updated Job: " + updatedJob
        );

        Assert.assertEquals(
                updatedJob,
                "Senior QA"
        );

    }

    @Test(priority = 4)
    public void negativeRegisterTest() {

        Response response =

                RestAssured
                        .given()

                        .when()
                        .get("/invalidEndpoint");

        response.then().statusCode(404);

        System.out.println(
                "Negative API Test Passed"
        );

    }

}