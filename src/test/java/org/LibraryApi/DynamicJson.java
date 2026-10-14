package org.LibraryApi;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.GoogleApi.ReusableMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DynamicJson {

    /*
    Note - Initially we were hardcoding the JSON in body itself. But, to look it cleaner or subtle way we have
    created the operate methods that will return JSON. But,we are still passing hardcoded values in JSON for
    example like address, flat etc. as we have seen in Location API.

    Step 1. We need to make JSON dynamic. As you can see that we are passing argument in "addBookPayLoad" method
    Step 2. Now, suppose we have to 20 books data then how pass that i.e parameterizing with multiple data sets


     */
    @Test(dataProvider = "BooksData")
    public void addBook(String bName, String bISBN, String bAisle, String bAuthor) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String addBookResponse = given().log().all().header("Content-Type", "application/json")
                //.body(LibraryApiPayload.addBookPayload("Wolf Street", "qwd1212", "234234", "Divyanshu Saxena" ))
                .body(LibraryApiPayload.addBookPayload(bName, bISBN, bAisle, bAuthor))
                .when().post("/Library/Addbook.php")
                .then().log().all().assertThat().statusCode(200)
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();

        JsonPath js1 = ReusableMethod.rawToJson(addBookResponse);
        String bookId = js1.get("ID");
        System.out.println("Book Id is :- " + bookId);

    }

    // Now, we have to parameterize the test with multiple data sets. For that we will use "DataProvider" in TestNG
    @DataProvider(name = "BooksData")
    // this is multidimensional array it is basically collection of arrays
    public Object[][] getBooksData() {
        return new Object[][]{
                {"Wolf Street", "qwd1212", "234234", "Divyanshu Saxena"},
                {"The Alchemist", "qwd1213", "234235", "Paulo Coelho"},
                {"The Power of Now", "qwd1214", "234236", "Eckhart Tolle"}
        };
    }

    /*
    If we have static JSON then we can pass making a method that will return JSON or by directly passing into the body
    */
}
