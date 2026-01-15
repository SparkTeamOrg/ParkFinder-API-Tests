package api.specifications;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static config.ConfigProvider.BASE_URI;
import static utility.TokenUtility.ACCESS_TOKEN;

public class BaseRequestSpecification {

    //Method for creating request specification with body ( used for POST or PUT requests )
    public static RequestSpecification generateRequestSpecification(String path, Object body) {
        return new RequestSpecBuilder()
                .setContentType("application/json")
                .setBaseUri(BASE_URI)
                .setBasePath(path)
                .addHeader("Authorization", "Bearer " + ACCESS_TOKEN)
                .setBody(body)
                .build();
    }

    //Method for creating request specification without body ( used for GET or DELETE requests )
    public static RequestSpecification generateRequestSpecification(String path) {
        return new RequestSpecBuilder()
                .setContentType("application/json")
                .setBaseUri(BASE_URI)
                .setBasePath(path)
                .addHeader("Authorization", "Bearer " + ACCESS_TOKEN)
                .build();
    }

    //Method for creating multipart request specification
    public static RequestSpecification generateMultipartRequestSpecification(String path) {
        return new RequestSpecBuilder()
                .setContentType("multipart/form-data")
                .setBaseUri(BASE_URI)
                .setBasePath(path)
                .addHeader("Authorization", "Bearer " + ACCESS_TOKEN)
                .build();
    }
}
