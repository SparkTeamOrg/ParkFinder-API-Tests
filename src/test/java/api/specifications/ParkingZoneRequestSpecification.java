package api.specifications;

import io.restassured.specification.RequestSpecification;

import static api.constants.EndpointPaths.*;
import static api.specifications.BaseRequestSpecification.generateRequestSpecification;

public class ParkingZoneRequestSpecification {

    public static RequestSpecification generateGetAllZonesSpecification() {
        return generateRequestSpecification(GET_ALL_PARKING_ZONES);
    }

    public static RequestSpecification generateGetZoneByIdSpecification(int id) {
        return generateRequestSpecification(GET_PARKING_ZONE_BY_ID).pathParam("id", id);
    }

    public static RequestSpecification generateCreateZoneSpecification(Object request) {
        return generateRequestSpecification(CREATE_NEW_PARKING_ZONE, request);
    }

    public static RequestSpecification generateUpdateZoneSpecification(Object request) {
        return generateRequestSpecification(UPDATE_PARKING_ZONE, request);
    }

    public static RequestSpecification generateDeleteZoneSpecification(int id) {
        return generateRequestSpecification(DELETE_PARKING_ZONE).pathParam("id", id);
    }
}
