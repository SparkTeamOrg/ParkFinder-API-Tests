package api.services;

import api.client.ApiClient;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ParkingZoneService {

    public static Response getAllParkingZones(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response getParkingZoneById(RequestSpecification requestSpecification) {
        return ApiClient.get(requestSpecification);
    }

    public static Response createNewParkingZone(RequestSpecification requestSpecification) {
        return ApiClient.post(requestSpecification);
    }

    public static Response updateParkingZone(RequestSpecification requestSpecification) {
        return ApiClient.put(requestSpecification);
    }

    public static Response deleteParkingZone(RequestSpecification requestSpecification) {
        return ApiClient.delete(requestSpecification);
    }
}
