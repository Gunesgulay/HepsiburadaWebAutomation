package com.hepsiburada.api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.Listeners;
import com.hepsiburada.listener.Listener;

import static io.restassured.RestAssured.given;

@Listeners(Listener.class)
public class SwaggerApiTest {

    String fileIdCode;

    @BeforeClass
    public void setup() {

        RestAssured.baseURI = "https://generator.swagger.io/api";
    }

    @Test(priority = 1, description = "Generate Client Library via POST Request")
    public void postClientGenerationTest() {

        String requestBody = "{\"swaggerUrl\": \"https://petstore.swagger.io/v2/swagger.json\"}";

        System.out.println("Sending POST Request with body: " + requestBody);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/gen/clients/java");

        System.out.println("POST Response: " + response.asString());

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "POST request failed! Expected 200 but got: " + statusCode);

        fileIdCode = response.jsonPath().getString("code");

        System.out.println("✅ Code Generated & Stored: " + fileIdCode);
    }

    @Test(priority = 2, description = "Verify Download Link via GET Request", dependsOnMethods = "postClientGenerationTest")
    public void getDownloadLinkTest() {

        Assert.assertNotNull(fileIdCode, "File code is null! The POST test might have failed.");

        System.out.println("Sending GET Request for file code: " + fileIdCode);

        Response response = given()
                .when()
                .get("/gen/download/" + fileIdCode);

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "GET request failed! Download link is not valid.");

        System.out.println("✅ GET Request Successful. Status Code: " + statusCode);
    }
}