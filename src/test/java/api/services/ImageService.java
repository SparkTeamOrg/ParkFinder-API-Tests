package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ImageService {

    public static Response uploadProfileImage(RequestSpecification requestSpecification) {
        return ApiClient.post(requestSpecification);
    }

    public static Response getProfileImage(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response deleteProfileImage(RequestSpecification requestSpecification) {
        return ApiClient.delete(requestSpecification);
    }
}
