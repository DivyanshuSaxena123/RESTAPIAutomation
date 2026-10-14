package org.GoogleApi;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class EndtoEndAutomation {
    public static void main(String[] args) {
        /*
        For automating the api it runs on 3 principle
        1. Given - all input details - All params(Query/Path), Headers, Authorization or body will go in give method
        2. When - Submit the Api - Resource and Http method will go in When method
        3. Then - Validate the response
         */

        /*
        In this scenario we will end to end automation of all api GET, POST, PUT
        1.We will add location data via API and fetch the "Place Id" from Output Json Response
        2.Then by using that "Place Id" we will update that location data
        3.Then by using that "Place Id" we will get that location data and validate the updated data
         */


        /*
        Step 1. First we will give base
        Step 2. Now here is body we are passing Json which does not look good so,
        for now we will create a method in another file that will return json that we are passing
        in body give method and we will call that method here and pass the return value in body method.
        We will see that in next code file

        Step 3. To extract any value from Json response we will user "extract().response().asString()" method in "then"
         */

        //-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        // If we want to see in console what all request we are sending and what all response we are getting then we can use log().all() method after given() and then() method
        RestAssured.baseURI = "https://rahulshettyacademy.com";


        //-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

        // ADD LOCATION API :-
        // Complete below code will be stored in string variable because we will use this response in next step to fetch place id and then we will update that place id and then we will get that place id and validate the updated data
        String response = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(EndtoEndAutomationPayload.addPlacePayload())
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200)
                .body("scope", equalTo("APP"))
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();


        /*
        Now, we have stored JSON response in a variable "response" but we can't simply fetch "place_id" from that response
        We have to parse that JSON response using "JSONPath" . "JsonPath" is a class in Rest Assured which is used to parse
        JSON response and fetch any value from that response by using key name. JsonPath takes String argument
        We will see how to use "JsonPath" in next code file
        */

        JsonPath js = new JsonPath(response); //JSONPath class will convert string to Json and then using method of JsonPath we can fetch any value from that Json
        // Note: If node or say key is present in nested JSON then we have to give by "ParentName.ChildName" understand more clearly in next example
        String placeId = js.getString("place_id");

        //---------------------------------------------------------------------------------------------------------------------------------------------------

        //UPDATE LOCATION API:-
        String updateAddress = "Summer Walk, Africa";
        given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(EndtoEndAutomationPayload.updatePlacePayload(placeId, updateAddress))
                .when().put("/maps/api/place/update/json")
                .then().log().all().assertThat().statusCode(200)
                .body("msg", equalTo("Address successfully updated"))
                .header("Server", "Apache/2.4.52 (Ubuntu)");

        //-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
        //GET LOCATION API:-
        /*
        So, there are 2 ways to verify that the address we have updated have been updated or not by putting assertion in ".body("address", equalTo(updateAddress))" this is rest assured method
        or we can also extract the response and then parse the response and then fetch the address and then compare it with updated address
         */

        /*
        1st Method :-
        given().log().all().queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when().get("/maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .body("address", equalTo("70 winter walk, USA"))
                .header("Server", "Apache/2.4.52 (Ubuntu)");
        */

        //2nd Method :-
        String updatedResponse = given().log().all().queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when().get("/maps/api/place/get/json")
                .then().assertThat().statusCode(200)
                .header("Server", "Apache/2.4.52 (Ubuntu)")
                .extract().response().asString();

        //JsonPath js2 = new JsonPath(updatedResponse);
        JsonPath js2 = ReusableMethod.rawToJson(updatedResponse);
        String actualAddress = js2.getString("address");
        // we can use "TestNg" i.e Assert to validate our address
        Assert.assertEquals(actualAddress, updateAddress, "Address is not updated correctly");
    }


    /*
    Few things to note here is
    1. Instead of passing JSON in body directly I have method in  the class. So,that code looks clean
    2. We can optimize our code more by make separate class where we can put all reusable methods like "JsonPath"
     */
}
