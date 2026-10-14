package org.GoogleApi;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;


/*
1. Print No of courses returned by API

2.Print Purchase Amount

3. Print Title of the first course

4. Print All course titles and their respective Prices

5. Print no of copies sold by RPA Course

6. Verify if Sum of all Course prices matches with Purchase Amount

These are the operation we need to perform on that json
*/

//In this example we are expecting that we will get such response from API, and we have to verify this thing
public class ComplexJsonParse {
    public static void main(String[] args) {
        JsonPath js = new JsonPath(EndtoEndAutomationPayload.nestedJsonPayload());

        //1. Print No of courses returned by API
        int courseSize = js.getInt("courses.size()");
        System.out.println("No of courses returned by API: " + courseSize);

        //2.Print Purchase Amount
        System.out.println("Purchase Amount: " + js.getInt("dashboard.purchaseAmount"));

        //3. Print Title of the first course
        String firstCourseTitle = js.getString("courses[0].title");
        System.out.println("Title of the first course: " + firstCourseTitle);

        //4. Print All course titles and their respective Prices
        for(int i=0; i<courseSize; i++){
            String courseTitle = js.getString("courses["+i+"].title");
            int coursePrice = js.getInt("courses["+i+"].price"); // It is not necessary that every time we need to store in an variable we  can directly pass -> System.out.printl(js.getInt("courses["+i+"].price").toString()) we have to add "toString()" bcz if we dont give it will throw an error why bcz println we accept string
            System.out.println("Course title: " + courseTitle + " Price: " + coursePrice);
        }

        //5. Print no of copies sold by RPA Course
        for(int j=0; j<courseSize; j++){
            String courseTitle = js.getString("courses["+j+"].title");
            if(courseTitle.equalsIgnoreCase("RPA")){
                int copiesSold = js.getInt("courses["+j+"].copies");
                System.out.println("No of copies sold by RPA Course: " + copiesSold);
                break;
            }
        }

        //6. Verify if Sum of all Course prices matches with Purchase Amount
        int totalCoursePrice = 0 ;
        for(int j=0; j<courseSize; j++) {
            int copiesSold = js.getInt("courses[" + j + "].copies");
            int price = js.getInt("courses[" + j + "].price");
            int coursePrice = copiesSold * price;
            totalCoursePrice = totalCoursePrice + coursePrice;
        }
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        Assert.assertEquals(totalCoursePrice, purchaseAmount);


    }
}
