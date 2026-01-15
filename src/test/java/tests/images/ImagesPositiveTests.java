package tests.images;

import api.services.ImageService;
import api.constants.StatusCodes;
import api.dtos.responses.BaseResponse;
import data_providers.ImagesDataProvider;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.base.BaseUserTest;
import utility.DatabaseUtility;

import java.io.File;
import java.net.URLConnection;

import static api.specifications.ImageRequestSpecification.*;
import static utility.ImageUtility.checkUrlResponseCode;
import static utility.ImageUtility.getImage;

public class ImagesPositiveTests extends BaseUserTest {

    @Test(dataProvider = "validImages", dataProviderClass = ImagesDataProvider.class)
    public void uploadImageTest(String imageName) {
        File image = getImage(imageName);
        String mimeType = URLConnection.guessContentTypeFromName(image.getName());

        RequestSpecification requestSpecification = generateUploadImageSpecification(image, mimeType);
        Response response = ImageService.uploadProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error uploading image ( isSuccessful = false )");
        Assert.assertTrue(checkUrlResponseCode(baseResponse.getData()),
                "Returned image url is not valid");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "User profile image updated successfully",
                "Message for successful upload was not returned");
    }

    @Test
    public void deleteImageTest() {
        DatabaseUtility.uploadImage("kotlin_logo_jpg.jpg");

        RequestSpecification requestSpecification = generateDeleteImageSpecification();
        Response response = ImageService.deleteProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code is not 200");

        BaseResponse<?> baseResponse = response.as(new TypeRef<BaseResponse<String>>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error deleting image ( isSuccessful = false )");
        Assert.assertNull(baseResponse.getData(),
                "Returned data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Image deleted successfully",
                "Message for successful deletion is not returned");
    }

    @Test
    public void getImageTest() {
        DatabaseUtility.uploadImage("kotlin_logo_png.png");

        RequestSpecification requestSpecification = generateGetImageSpecification();
        Response response = ImageService.getProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting profile image ( isSuccessful = false )");
        Assert.assertTrue(checkUrlResponseCode(baseResponse.getData()),
                "Returned image url is not valid");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Image found successfully",
                "Message for successful profile image url retrieve was not returned");
    }
}