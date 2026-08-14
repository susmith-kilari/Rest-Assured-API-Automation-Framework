package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetPostTest {
    @BeforeClass
    public void setup(){
        BaseTest.setup();
    }
    @Test
    public void getPost() {
        Response response = given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .extract()
                .response();
      response.prettyPrint();


    }


}
