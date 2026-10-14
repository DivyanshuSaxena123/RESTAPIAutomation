package org.JsonFile;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.GoogleApi.ReusableMethod;
import org.LibraryApi.LibraryApiPayload;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;

/*
In this we will learn how we can directly call JSON file into the body. Instead of passing JSON into body or calling method which is returning JSON into body.
But as we know that "body" only accepts "String" .
Steps - Therefore, first we need to convert JSON File content to String and to do this -> (Content of JSON File first convert into Byte) -> ByteData into String


*/
public class CallingJsonFileDirectlyIntoBody {
    public static void main(String[] args) throws IOException {
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(new String(Files.readAllBytes(Paths.get("/Users/punchh_divyanshu/Documents/AddLocation.json"))))
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200);

    }
}
