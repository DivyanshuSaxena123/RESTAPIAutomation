package org.POJOClasses;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.GoogleApi.ReusableMethod;
import org.POJOClasses.Deserialization.*;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class AutomationUsingDeserialization {
    public static void main(String[] args){
        // Now as we know previously if we have to fetch any data from Output JSON Response we have extract response as String and then we have to use JsonPath class to fetch the data from JSON Response but now we can directly fetch the data from JSON Response by using POJO Classes and Deserialization concept.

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
        Deserialization gc = given().log().all()
                .queryParam("access_token", token)
                .when().get("/oauthapi/getCourseDetails")
                .as(Deserialization.class);



        /*
        Now let say we want to fetch "LinkedIn" and "Instructor" URL from that JSON Response then we can simply
        do like this pls see below as you see (line no 34) is very important
         */

        System.out.println(gc.getLinkedIn());
        System.out.println(gc.getInstructor());


        /*
        Next query is we have to print the course price of "Soap UI" course write logic for this
        There are 2 ways to do this
        1. We know in which "couseSubject" and at what index it is present
        System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
        2. We can write logic to fetch the price of "Soap UI" course by using for loop and if condition
         */
        List<Api> courseDetails = gc.getCourses().getApi();
        for(int i=0; i<courseDetails.size(); i++){
            if(courseDetails.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
            {
                System.out.println(courseDetails.get(i).getPrice());
            }
        }

        /*
        Next query is we have to print the all course title of WebAutomation and also compare the course title
        with expected as array
        */
        String [] a = {"Selenium Webdriver Java","Cypress","Protractor"};
        List<WebAutomation> coursesWeb = gc.getCourses().getWebAutomation();

        //In order to compare it our o/p with "a" array we need to store title in Array
        ArrayList<String> b = new ArrayList<String>();
        for(int i=0; i<coursesWeb.size(); i++){
            System.out.println(coursesWeb.get(i).getCourseTitle());
            b.add(coursesWeb.get(i).getCourseTitle());
        }

        // Now, as we know "a" is array and "b" is arrayList it is for us to convert "a" array into ArrayList and then we can compare both ArrayList by using "equals" method
         List<String> expectedArray = Arrays.asList(a); // this will convert "a" array into ArrayList


        Assert.assertTrue(expectedArray.equals(b)); // this will compare both ArrayList and return true if both are same otherwise it will return false


    }

}



/*
Just for knowledge suppose if we have covert response of Deserialization into Json object

WebAutomation ws = new WebAutomation();
        ws.setPrice("22");
        ws.setCourseTitle("Selenium Webdriver Java");

        WebAutomation ws1 = new WebAutomation();
        ws1.setPrice("2");
        ws1.setCourseTitle("Sele Webdriver Java");

        Mobile m = new Mobile();
        Api a = new Api();
        Mobile m1 = new Mobile();
        Api a1 = new Api();

        m.setCourseTitle("Mobile App Testing");
        m.setPrice("20");

        a.setCourseTitle("SoapUI Webservices testing");
        a.setPrice("10");

        m1.setCourseTitle("Mobile App Testing 2");
        m1.setPrice("25");

        a1.setCourseTitle("SoapUI Webservices testing 2");
        a1.setPrice("15");

        List<WebAutomation> q = new ArrayList<>();
        List<Mobile> x = new ArrayList<>();
        List<Api> z = new ArrayList<>();
        q.add(ws1);
        q.add(ws);
        x.add(m);
        x.add(m1);
        z.add(a);
        z.add(a1);

        Courses c = new Courses();
        c.setApi(z);
        c.setWebAutomation(q);
        c.setMobile(x);

        Deserialization d = new Deserialization();
        d.setCourses(c);

 */
