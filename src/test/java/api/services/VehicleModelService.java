package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class VehicleModelService {

    public static Response getVehicleModelById(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response getVehicleModelsByBrandId(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response createVehicleModel(RequestSpecification requestSpecification) {
        return ApiClient.post(requestSpecification);
    }

    public static Response updateVehicleModel(RequestSpecification requestSpecification) {
        return ApiClient.put(requestSpecification);
    }

    public static Response deleteVehicleModel(RequestSpecification requestSpecification) {
        return ApiClient.delete(requestSpecification);
    }
}
