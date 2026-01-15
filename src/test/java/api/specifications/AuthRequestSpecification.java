package api.specifications;

import io.restassured.specification.RequestSpecification;

import static api.constants.EndpointPaths.AUTH_LOGIN;
import static api.constants.EndpointPaths.AUTH_UPDATE;

public class AuthRequestSpecification {

    public static RequestSpecification generateLoginSpecification(Object request) {
        return BaseRequestSpecification.generateRequestSpecification(AUTH_LOGIN, request);
    }

    public static RequestSpecification generateUpdateSpecification(Object request) {
        return BaseRequestSpecification.generateRequestSpecification(AUTH_UPDATE, request);
    }
}
