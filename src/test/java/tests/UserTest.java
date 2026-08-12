package tests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;

public class UserTest {

    @Test
    public void getUser(){
        given()
                .when()
                .get("https://dummyjson.com/users/1")
                .then()
                .statusCode(200)
        .body("id",equalTo(1));
    }
    @Test
    public void createUser(){
        String requestBody="{"
                +"\"firstName\":\"Susmith\","
                +"\"lastName\":\"QA\","
                +"\"age\":20"
                +"}";

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("https://dummyjson.com/users/add")
                .then()
                .statusCode(201)
                .body("firstName",equalTo("Susmith"));

    }
    @Test
    public void UpdateUser(){
        String requestBody="{"
                +"\"firstName\":\"Susmith updated\","
                +"\"lastName\":\"QA\","
                +"\"age\":23"
                +"}";

        given()

                .contentType("application/json")
                .body(requestBody)
                .when()
                .put("https://dummyjson.com/users/2")

                .then()
                .statusCode(200)
                .log().all();
    }
    @Test
    public void PartialUpdate(){
        String requestBody="{"
                +"\"age\":25"
                +"}";
        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .patch("https://dummyjson.com/users/2")
                .then()
                .statusCode(200)
                .log().all();
    }
    @Test
    public void removeUser(){
        given()
                .when()
                .delete("https://dummyjson.com/users/2")
                .then()
                .statusCode(200)
                .log().all();
    }
}
