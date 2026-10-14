package org.GraphQL;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.given;


/*
Here, we are automation graphql api using automation
Here comes the tricky part as in previous api we were passing "JSON" in body but here query it is not in JSON format
Note: GraphQL explorer internally convert the "Query" int "Json". so, in body we cannot pass query either we
manually convert to json. or we can copy from "network" logger
*/
public class GraphQLScript {
    public static void main(String[] args) {


        // Mutation
        String newCharacter = "Bakers";
        String mutationresp = given()
                .log().all()
                .header("Content-Type", "application/json")
                .body("{\"query\":\"mutation($locationName : String!, $characterName : String!) {\\n\\n  createLocation(location: {name:$locationName ,type: \\\"Country\\\",dimension:\\\"big\\\"}){\\n    id\\n  }\\n  createCharacter(character: \\n    {name:$characterName ,type: \\\""+newCharacter+"\\\" , status: \\\"sta\\\", species:\\\"spe\\\",gender:\\\"mal\\\",image:\\\"pn\\\",originId: 2528, locationId: 2428})\\n    {\\n      id\\n    } \\n \\n  \\n}\\n\",\"variables\":{\"locationName\":\"Australia\",\"characterName\":\"Bobby\"}}")
                .when().post("https://rahulshettyacademy.com/gq/graphql")
                .then().extract().response().asString();

        System.out.println(mutationresp);





    }
}


//As we know variables we are passing hardcoded value in body therefore to prev
