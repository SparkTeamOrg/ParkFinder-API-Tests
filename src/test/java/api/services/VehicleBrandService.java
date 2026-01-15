package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class VehicleBrandService {

    public static Response getVehicleBrandById(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response getAllVehicleBrands(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response createVehicleBrand(RequestSpecification requestSpecification) {
        return ApiClient.post(requestSpecification);
    }

    public static Response updateVehicleBrand(RequestSpecification requestSpecification) {
        return ApiClient.put(requestSpecification);
    }

    public static Response deleteVehicleBrand(RequestSpecification requestSpecification) {
        return ApiClient.delete(requestSpecification);
    }
}
