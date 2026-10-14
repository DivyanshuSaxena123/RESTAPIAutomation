package org.OAuth2;

import io.restassured.path.json.JsonPath;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static io.restassured.RestAssured.given;

public class OAuth2Authorization {
    public static void main(String[] args) throws InterruptedException {

/*
        System.setProperty("webdriver:driver:chrome", "/Users/punchh_divyanshu/Downloads/chromedriver-mac-x64/chromedriver");
        WebDriver driver = new ChromeDriver();
        driver.get("https://accounts.google.com/o/oauth2/v2/auth?scope=https://www.googleapis.com/auth/userinfo.email&auth_url=https://accounts.google.com/o/oauth2/v2/auth&client_id=692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com&response_type=code&redirect_uri=https://rahulshettyacademy.com/getCourse.php");
        driver.findElement(By.cssSelector("input[type='email']")).sendKeys("srinath19830");
        driver.findElement(By.cssSelector("input[type='email']")).sendKeys(Keys.ENTER);
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys("password");
        driver.findElement(By.cssSelector("input[type='password']")).sendKeys(Keys.ENTER);
        Thread.sleep(4000);
        String url = driver.getCurrentUrl();
        // Now we fetch the code from the URL
        String code = url.split("code=")[1].split("&scope")[0];
        In latest Google does not allow to automate the google sign it give error. so, we will manually do this and grab url
 */
        String url  = "https://rahulshettyacademy.com/getCourse.php?iss=https%3A%2F%2Faccounts.google.com&code=4%2F0Aci98E_dkPWI3YNDCLNXXY1QWQOzlaAfX7gr0TSLI4goa-ECHoaVwyCZxAOJ6DdBQjmJ3g&scope=email+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email+openid&authuser=0&prompt=consent";
        String code = url.split("code=")[1].split("&scope")[0];


        //generate access token
        // here we have urlencodingenabled = false bcz code might have special character if we not mark "urlencodingEnabled(false)" then it will give covert special char to numeric, and we don't want to that
        String accessTokenResp = given().log().all()
                .urlEncodingEnabled(false)
                .queryParams("code", code)
                .queryParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .queryParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
                .queryParams("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
                .queryParams("grant_type", "authorization_code")
                .when().post("https://www.googleapis.com/oauth2/v4/token").asString();

        JsonPath js = new JsonPath(accessTokenResp);
        String accessToken = js.getString("access_token");



        // Course detail using access token
        String response = given().log().all()
                .queryParams("access_token",accessToken)
                .when().get("https://rahulshettyacademy.com/getCourse.php").asString();

        System.out.println(response);





    }
}
