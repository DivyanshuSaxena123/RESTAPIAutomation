package org.ECommerceApi;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.testng.Assert;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class ECommerce {
    public static void main(String[] args){

        //Instead of writing duplicate i will write optimized code and will also user "Spec Builders"

        //Step 1 - login into the application

        RequestSpecification reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();

        ResponseSpecification resSpec = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();

        Login login = new Login();
        login.setUserEmail("divyanshusaxena41@gmail.com");
        login.setUserPassword("Test@123");

        RequestSpecification reqLogin = given().log().all().spec(reqSpec)
                .body(login);
        LoginOutputResponse respLogin = reqLogin.when().post("/api/ecom/auth/login")
                .then().log().all().spec(resSpec).extract().body().as(LoginOutputResponse.class);

        String userToken = respLogin.getToken();
        String userId = respLogin.getUserID();

        //Step 2 - Create a product into the application
        RequestSpecification reqProductSpec = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", userToken)
                .build();

        ResponseSpecification respProductSpec = new ResponseSpecBuilder()
                .expectStatusCode(201)
                .build();


        RequestSpecification addProduct = given().log().all().spec(reqProductSpec)
                .param("productName", "Laptop")
                .param("productAddedBy", userId)
                .param("productCategory", "Electronics")
                .param("productSubCategory", "Laptop")
                .param("productPrice", "50000")
                .param("productDescription", "Lenovo Laptop")
                .param("productFor", "Everyone")
                .multiPart("productImage", new File("/Users/punchh_divyanshu/Downloads/Laptop.png"));



        RequestSpecification reqProduct = given().log().all().spec(addProduct);
        CreateProductOutputResponse respProduct = reqProduct.when().post("/api/ecom/product/add-product")
                .then().log().all().spec(respProductSpec).extract().response().as(CreateProductOutputResponse.class);

        String productID = respProduct.getProductId();


        //Step 3 - Create Order
        // We will use the Step 2 "respProductSpec" as it is common for "Create order" API as well because it also return 201 status code and we will create new "RequestSpecification" for "Create Order" API as it is different from "Create Product" API because of different body and different resource as well.
        RequestSpecification reqCreateOrderSpec =  new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", userToken)
                .setContentType(ContentType.JSON)
                .build();

        Orders order = new Orders();
        order.setCountry("India");
        order.setProductOrderedId(productID);

        ArrayList<Orders> myOrders = new ArrayList<>();
        myOrders.add(order);

        CreateOrder orderCreate = new CreateOrder();
        orderCreate.setOrders(myOrders);

        RequestSpecification reqOrder = given().log().all().spec(reqCreateOrderSpec)
                .body(orderCreate);
        CreateOrderOutputResponse respOrder = reqOrder.when().post("/api/ecom/order/create-order")
                .then().log().all().spec(respProductSpec).extract().response().as(CreateOrderOutputResponse.class);



        //Step 4 - Delete Product because we have to maintain the data integrity and we cannot keep on adding the product and order into the application because of testing purpose. So, we will delete the product which we have created in step 2 and for that we need "productID" which we have already stored in a variable in step 2 and then we will pass that productID in path parameter and then we will hit delete API .
        RequestSpecification reqDeleteSpec = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("Authorization", userToken)
                .build();

        RequestSpecification reqDelete = given().log().all().spec(reqDeleteSpec)
                .pathParam("productID", productID);
        String respDelete = reqDelete.when().delete("/api/ecom/product/delete-product/{productID}")
                .then().log().all().spec(resSpec).extract().response().asString();

        JsonPath message =  new JsonPath(respDelete);
        Assert.assertEquals(message.get("message"), "Product Deleted Successfully");


        //Step 5 -  Get Order Details homework










    }
}
