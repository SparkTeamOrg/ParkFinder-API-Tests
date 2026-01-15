package api.specifications;

import io.restassured.specification.RequestSpecification;

import static api.constants.EndpointPaths.*;
import static api.specifications.BaseRequestSpecification.generateRequestSpecification;

public class VehicleBrandRequestSpecification {

    public static RequestSpecification generateGetVehicleBrandByIdSpecification(int id) {
        return generateRequestSpecification(GET_VEHICLE_BRAND_BY_ID).queryParam("id", id);
    }

    public static RequestSpecification generateGetAllVehicleBrandsSpecification() {
        return generateRequestSpecification(GET_ALL_VEHICLE_BRANDS);
    }

    public static RequestSpecification generateCreateVehicleBrandSpecification(String brandName) {
        return generateRequestSpecification(CREATE_VEHICLE_BRAND).queryParam("name", brandName);
    }

    public static RequestSpecification generateUpdateVehicleBrandSpecification(Object request) {
        return generateRequestSpecification(UPDATE_VEHICLE_BRAND, request);
    }

    public static RequestSpecification generateDeleteVehicleBrandSpecification(int id) {
        return generateRequestSpecification(DELETE_VEHICLE_BRAND).queryParam("id", id);
    }
}