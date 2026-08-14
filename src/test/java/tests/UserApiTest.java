package tests;

import POJO.Post;
import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import specifications.RequestSpec;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class UserApiTest {
    @BeforeClass
    public void setup() {
        BaseTest.setup();
    }

    @Test
    public void createGetAndUpdatePost() {
        Post post = new Post(1, "Rest Assured", "API Automation");

        Response response = given()
                .spec(RequestSpec.getRequestSpec())
                .body(post)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Rest Assured"))
                .body("body", equalTo("API Automation"))
                .extract()
                .response();
        response.prettyPrint();

        int CreatepostID = response.jsonPath().getInt("id");

        System.out.println("Create " + CreatepostID);
        int postID = 1;

        given()
                .pathParam("id", postID)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(200)
                .body("id", equalTo(postID));


        Post UpdatePost = new Post(1, "Updated Rest Assured", "Updated API Automation");
        Response updateResponse = given()
                .pathParam("id", postID)
                .spec(RequestSpec.getRequestSpec())
                .body(UpdatePost)
                .when()
                .put("/posts/{id}")
                .then()
                .statusCode(200)
                .body("title", equalTo("Updated Rest Assured"))
                .body("body", equalTo("Updated API Automation"))
                .extract()
                .response();

        updateResponse.prettyPrint();

        given()
                .pathParam("id", postID)
                .when()
                .delete("/posts/{id}")
                .then()
                .statusCode(200);
        System.out.println("deleted successfully");
    }

    @DataProvider(name = "postData")
    public Object[][] postData() {

        return new Object[][]{
                {1, "Rest Assured", "API Automation"},
                {2, "Selenium", "UI Automation"},
                {3, "TestNG", "Test Framework"}
        };
    }


    @Test(dataProvider = "postData")
    public void createAndPostWithDifference(
            int userID,
            String title,
            String body) {

        Post post = new Post(userID, title, body);

        given()
                .spec(RequestSpec.getRequestSpec())
                .body(post)

                .when()
                .post("/posts")

                .then()
                .statusCode(201)
                .body("userID", equalTo(userID))
                .body("title", equalTo(title))
                .body("body", equalTo(body));
    }
    @Test
    public void getInvalidPost(){
        given()
                .pathParam("id",9999)
                .when()
                .get("/posts/{id}")
                .then()
                .statusCode(404);

    }
}







