package api.client;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {

    // Method for sending get request
    public static Response get(RequestSpecification requestSpecification) {
        return RestAssured.given().log().uri().log().body().spec(requestSpecification).when().get()
                .then().log().status().log().body().extract().response();
    }

    //Method for sending post request
    public static Response post(RequestSpecification requestSpecification) {
        return RestAssured.given().log().uri().log().body().spec(requestSpecification).when().post()
                .then().log().status().log().body().extract().response();
    }

    //Method for sending put request
    public static Response put(RequestSpecification requestSpecification) {
        return RestAssured.given().log().uri().log().body().spec(requestSpecification).when().put()
                .then().log().status().log().body().extract().response();
    }

    //Method for sending delete request
    public static Response delete(RequestSpecification requestSpecification) {
        return RestAssured.given().log().uri().log().body().spec(requestSpecification).when().delete()
                .then().log().status().log().body().extract().response();
    }
}