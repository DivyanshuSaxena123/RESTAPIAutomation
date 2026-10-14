package org.Excel;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class excelDataUsingHashMap {
    @Test
    public void addBook() throws IOException {
        /*
        Here we will learn how to read data from Excel and use that data in our test cases. This is called data driven testing. We will use Apache POI API to read data from excel. We will create a method which will take test case name as input and return the data of that test case
        by reteriveing from Excel and store data into "HashMap" and then we will pass it directly to body. "REST Assured" will convert into JSON
         */
        dataDriven l = new dataDriven();
        ArrayList<String> a = l.getData("RestAddBook");
        HashMap<String, Object> map = new HashMap<>();
        map.put("name", a.get(1));
        map.put("isbn", a.get(2));
        map.put("aisle",a.get(3));
        map.put("author",a.get(4));

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String addBookResponse = given().log().all().header("Content-Type", "application/json")
                //.body(LibraryApiPayload.addBookPayload("Wolf Street", "qwd1212", "234234", "Divyanshu Saxena" ))
                .body(map)
                .when().post("/Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();

    }




}
