package tests.images;

import api.services.ImageService;
import api.constants.StatusCodes;
import api.dtos.responses.BaseResponse;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.base.BaseUserTest;

import java.io.File;
import java.net.URLConnection;

import static api.constants.EndpointPaths.UPLOAD_IMAGE;
import static api.specifications.ImageRequestSpecification.generateUploadImageSpecification;
import static utility.ImageUtility.getImage;
import static api.specifications.BaseRequestSpecification.generateMultipartRequestSpecification;

public class ImagesNegativeTests extends BaseUserTest {

    @Test
    public void nonFileUploadTest() {
        RequestSpecification requestSpecification = generateMultipartRequestSpecification(UPLOAD_IMAGE).multiPart("ProfileImage", "");
        Response response = ImageService.uploadProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Bad request status code was not returned");

        var errorMessage = response.jsonPath().getString("errors.ProfileImage[0]");

        Assert.assertEquals(errorMessage, "The ProfileImage field is required.",
                "Error message for invalid profile image was not returned");
    }

    @Test
    public void invalidFileTypeUploadTest() {
        File textFile = getImage("text_file.txt");
        String mimeType = URLConnection.guessContentTypeFromName(textFile.getName());

        RequestSpecification requestSpecification = generateUploadImageSpecification(textFile, mimeType);
        Response response = ImageService.uploadProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "isSuccessful is set to true despite invalid file type");
        Assert.assertNull(baseResponse.getData(),
                "Data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Invalid file type",
                "Invalid type message was not returned");
    }

    @Test
    public void invalidFileExtensionUploadTest() {
        File image = getImage("image.gif");

        RequestSpecification requestSpecification = generateUploadImageSpecification(image, "image/jpeg");
        Response response = ImageService.uploadProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "isSuccessful is set to true despite invalid file extension");
        Assert.assertNull(baseResponse.getData(),
                "Data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Invalid file extension",
                "Invalid extension message was not returned");
    }
}
