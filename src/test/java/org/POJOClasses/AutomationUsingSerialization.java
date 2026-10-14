package org.POJOClasses;

import io.restassured.RestAssured;
import org.POJOClasses.Serialization.Location;
import org.POJOClasses.Serialization.Serialization;

import java.util.ArrayList;

import static io.restassured.RestAssured.given;

public class AutomationUsingSerialization {

    //For this we will be "GoogApi" that we used previously in which we send the data

    public static void main(String[] args) {

        Serialization insertValue = new Serialization();
        //In order to set lat and lon we will fist make object of Location class
        Location locData   = new Location();
        locData.setLat("-38.383494");
        locData.setLng("33.427362");
        insertValue.setLocation(locData);
        insertValue.setAccuracy("50");
        insertValue.setName("Frontline house");
        insertValue.setPhone_number("(+91) 983 893 3937");
        insertValue.setAddress("29, side layout, cohen 09");
        ArrayList<String> t = new ArrayList<String>();
        t.add("Shoe Park");
        t.add("Shop");
        insertValue.setTypes(t);
        insertValue.setWebsite("http://google.com");
        insertValue.setLanguage("French-IN");

        RestAssured.baseURI = "https://rahulshettyacademy.com";
        given().log().all()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(insertValue)
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200);


    }
}
