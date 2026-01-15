package api.specifications;

import io.restassured.specification.RequestSpecification;

import static api.constants.EndpointPaths.*;
import static api.specifications.BaseRequestSpecification.generateRequestSpecification;

public class VehicleModelRequestSpecification {

    public static RequestSpecification generateGetVehicleModelByIdSpecification(int id) {
        return generateRequestSpecification(GET_VEHICLE_MODEL_BY_ID).queryParam("id", id);
    }

    public static RequestSpecification generateGetVehicleModelsByBrandIdSpecification(int brandId) {
        return generateRequestSpecification(GET_VEHICLE_MODELS_BY_BRAND_ID).pathParam("brandId", brandId);
    }

    public static RequestSpecification generateCreateVehicleModelSpecification(Object request) {
        return generateRequestSpecification(CREATE_VEHICLE_MODEL, request);
    }

    public static RequestSpecification generateUpdateVehicleModelSpecification(Object request) {
        return generateRequestSpecification(UPDATE_VEHICLE_MODEL, request);
    }

    public static RequestSpecification generateDeleteVehicleModelSpecification(int id) {
        return generateRequestSpecification(DELETE_VEHICLE_MODEL).queryParam("id", id);
    }
}