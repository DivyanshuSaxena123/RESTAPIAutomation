package org.JiraApi;


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.GoogleApi.ReusableMethod;

import java.io.File;

import static io.restassured.RestAssured.given;



/*
Here we will learn about how to Automate Jira Api.

TASK-Create a bug on Jira by using API and attach screenshot of failed test

Step 1. Create a Jira Account and create a project in that account in "Scrum Board"
Step 2. Now, we can cannot directly access the api while using the api we have to authorize it also.
So, we have to generated access token and for this to generate access token for "Basic Authentication"
Step 3. Once token is generated we cannot directly pass it. we have to encode it base64
Step 4. "useremail:api_token" -
divyanshusaxena41@gmail.com:ATATT3xFfGF0hqG2hLb_CEXuB8kWiVkG-qRg4ILNPM8TNWCbPc6dV80-gcx6kL1N9QoiDrF0SUYPP9tWRlPRAkZo8LsRkjJNaK2Kn7yJ5I2PPmXEQZxE4ueOa2HTXT3a3zh3pflU30yx5GFdaM2Ojn0qFy39iCK2x-_tqZ-ZZeGMIldc57G_wWY=C8D67467

Step 5. To convert that into base 64 this is the command need to hit in terminal
"echo -n "usermail:api_token" | base64
therefore, it will look like this

echo -n divyanshusaxena41@gmail.com:ATATT3xFfGF0hqG2hLb_CEXuB8kWiVkG-qRg4ILNPM8TNWCbPc6dV80-gcx6kL1N9QoiDrF0SUYPP9tWRlPRAkZo8LsRkjJNaK2Kn7yJ5I2PPmXEQZxE4ueOa2HTXT3a3zh3pflU30yx5GFdaM2Ojn0qFy39iCK2x-_tqZ-ZZeGMIldc57G_wWY=C8D67467 | base64

This is converted value

ZGl2eWFuc2h1c2F4ZW5hNDFAZ21haWwuY29tOkFUQVRUM3hGZkdGMGhxRzJoTGJfQ0VYdUI4a1dpVmtHLXFSZzRJTE5QTThUTldDYlBjNmRWODAtZ2N4NmtMMU45UW9pRHJGMFNVWVBQOXRXUmxQUkFrWm84THNSa2pKTmFLMktuN3lKNUkyUFBtWEVRWnhFNHVlT2EySFRYVDNhM3poM3BmbFUzMHl4NUdGZGFNMk9qbjBxRnkzOWlDSzJ4LV90cVotWlplR01JbGRjNTdHX3dXWT1DOEQ2NzQ2Nw==

Note:- you must be wondering how we get to know that we have to create toke and how . So, by readin document we have got that -"https://developer.atlassian.com/cloud/jira/platform/basic-auth-for-rest-apis/"


Step 6 -  Once bug is created then we have to attach the screenshot as well. For that we have to hit another API and that is "https://your-domain.atlassian.net/rest/api/3/issue/{issueIdOrKey}/attachments" and as we can
we need issueID to attach screenshot. So, while creating the bug we will etraxct id from json response and then we will pass that id in path parameter and then we will attach the screenshot.
*/


public class CreateBug {
    public static void main(String[] args) {

        RestAssured.baseURI="https://divyanshusaxena41.atlassian.net";


        // Task 1 - Created Bug and Fetch the Bug Id
        String outputResponse = given().log().all()
                .header("Content-Type", "application/json")
                .header("Authorization", "Basic ZGl2eWFuc2h1c2F4ZW5hNDFAZ21haWwuY29tOkFUQVRUM3hGZkdGMFk0NnpSbkQyM0kwcjZkemNUTjNGa1dDbllmXzhLVUN1M3I5REgtTUYyWENjVWVhdVh1SXdlSWhVdDhYc19zZmNNMTM0MmVDRWR3ZTBUVThLYTluOWlMd3BfMkk0bU81eVk4RnhCM282dGxXd2ktaC1UcTdzWWsyR2ZyeWRseHkwRHJ1T05IMzc2ZmltZzRIRW9QekJNUnRGQkZoOWNqb3NoUmI3QURwN3YxOD1ERDlGNUVGNA==")
                .body(Bug.createBugPayload()).when().post("/rest/api/3/issue")
                .then().log().all().assertThat().statusCode(201)
                .extract().response().asString();

        JsonPath js = ReusableMethod.rawToJson(outputResponse);
        String bugId = js.getString("id");
        System.out.println("Bug Id is :- " + bugId);


        //Task 2 - Add attachment
        given().log().all()
                .header("X-Atlassian-Token", "no-check")
                .header("Authorization", "Basic ZGl2eWFuc2h1c2F4ZW5hNDFAZ21haWwuY29tOkFUQVRUM3hGZkdGMFk0NnpSbkQyM0kwcjZkemNUTjNGa1dDbllmXzhLVUN1M3I5REgtTUYyWENjVWVhdVh1SXdlSWhVdDhYc19zZmNNMTM0MmVDRWR3ZTBUVThLYTluOWlMd3BfMkk0bU81eVk4RnhCM282dGxXd2ktaC1UcTdzWWsyR2ZyeWRseHkwRHJ1T05IMzc2ZmltZzRIRW9QekJNUnRGQkZoOWNqb3NoUmI3QURwN3YxOD1ERDlGNUVGNA==")
                .pathParams("key", bugId)
                .multiPart("file", new File("/Users/punchh_divyanshu/Downloads/HootWing.jpeg"))
                .when().post("/rest/api/3/issue/{key}/attachments")
                .then().log().all().assertThat().statusCode(201);

    }
}
