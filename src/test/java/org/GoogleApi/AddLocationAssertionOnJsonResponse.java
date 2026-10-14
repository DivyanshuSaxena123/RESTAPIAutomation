package org.GoogleApi;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class AddLocationAssertionOnJsonResponse {
    public static void main(String[] args) {
        /*
        For automating the api it runs on 3 principle
        1. Given - all input details - All params(Query/Path), Headers, Authorization or body will go in give method
        2. When - Submit the Api - Resource and Http method will go in When method
        3. Then - Validate the response
         */

        //First we will automation Add location Api

        // Step 1. First we will give base URI
        // If we want to see in console what all request we are sending and what all response we are getting then we can use log().all() method after given() and then() method
        // Now in this code we are adding assertion on JSON response and Header also in then method that we get as output
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body("{\n" +
                        "  \"location\": {\n" +
                        "    \"lat\": -38.383494,\n" +
                        "    \"lng\": 33.427362\n" +
                        "  },\n" +
                        "  \"accuracy\": 50,\n" +
                        "  \"name\": \"Frontline house\",\n" +
                        "  \"phone_number\": \"(+91) 983 893 3937\",\n" +
                        "  \"address\": \"29, side layout, cohen 09\",\n" +
                        "  \"types\": [\n" +
                        "    \"shoe park\",\n" +
                        "    \"shop\"\n" +
                        "  ],\n" +
                        "  \"website\": \"http://google.com\",\n" +
                        "  \"language\": \"French-IN\"\n" +
                        "}").when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.18 (Ubuntu)");

    }
}
