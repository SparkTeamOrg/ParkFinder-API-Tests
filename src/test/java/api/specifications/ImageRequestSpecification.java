package api.specifications;

import io.restassured.specification.RequestSpecification;

import java.io.File;

import static api.constants.EndpointPaths.*;
import static api.specifications.BaseRequestSpecification.generateMultipartRequestSpecification;
import static api.specifications.BaseRequestSpecification.generateRequestSpecification;

public class ImageRequestSpecification {

    public static RequestSpecification generateUploadImageSpecification(File image, String mimeType) {
        return generateMultipartRequestSpecification(UPLOAD_IMAGE).multiPart("ProfileImage", image, mimeType );
    }

    public static RequestSpecification generateGetImageSpecification() {
        return generateRequestSpecification(GET_IMAGE);
    }

    public static RequestSpecification generateDeleteImageSpecification() {
        return generateRequestSpecification(DELETE_IMAGE);
    }
}
