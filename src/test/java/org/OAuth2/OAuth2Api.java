package org.OAuth2;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.GoogleApi.ReusableMethod;

import static io.restassured.RestAssured.form;
import static io.restassured.RestAssured.given;

/*
We need to understand what is the purpose of OAuth. Purpose of OAuth is more security
OAuth2.0 Grant Type are of 3 types
1. Client Credential - In this we will require "ClientId" and "ClientSecretKey" to generate access toke from OAuth Server
2. Password - In this we will require "Username" and "Password" to generate access toke from OAuth Server
3. Authorization Code - In this we will require code to generate access toke from OAuth Server

Please see video for better understanding but for now in layman term. just understand OAuth basically act as server when to 2 api talk to
each other in backend.
*/
public class OAuth2Api {
    public static void main(String[] args) {
        /*
        In this we will learn how to get access token and then use that access token to access the API which is protected by OAuth2.0 for fetching course details
         */
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String accessToken = given().log().all()
                .formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .formParams("grant_type", "client_credentials")
                .formParams("scope", "trust")
                .when().post("/oauthapi/oauth2/resourceOwner/token")
                .then().log().all().assertThat().statusCode(200).extract().response().asString();

        // In above we can add ".asString()" just after post call also. Instead of writing after "then()"

        JsonPath js = ReusableMethod.rawToJson(accessToken);
        String token = js.getString("access_token");
        System.out.println("Access Token is :- " + token);


        //Now we will fetch the course details by using that access token which we have generated
        given().log().all()
                .queryParam("access_token", token)
                .when().get("/oauthapi/getCourseDetails")
                .then().log().all().assertThat().statusCode(401);

    }
}
