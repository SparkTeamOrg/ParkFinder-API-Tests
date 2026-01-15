package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class AuthService {

    public static Response login(RequestSpecification requestSpecification) {
        return ApiClient.post(requestSpecification);
    }

    public static Response updateUser(RequestSpecification requestSpecification) {
        return ApiClient.put(requestSpecification);
    }
}
