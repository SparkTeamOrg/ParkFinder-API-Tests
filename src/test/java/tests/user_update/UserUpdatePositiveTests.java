package tests.user_update;

import api.services.AuthService;
import api.constants.StatusCodes;
import api.dtos.requests.UpdateUserRequest;
import api.dtos.responses.BaseResponse;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import tests.base.BaseUserTest;
import utility.DatabaseUtility;

import static api.specifications.AuthRequestSpecification.generateUpdateSpecification;

public class UserUpdatePositiveTests extends BaseUserTest {

    @Test
    public void userUpdateTest() {
        UpdateUserRequest request = new UpdateUserRequest("John", "Doe");
        RequestSpecification requestSpecification = generateUpdateSpecification(request);
        Response response = AuthService.updateUser(requestSpecification);
        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error updating user ( status code was not 200 )");
        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error updating user ( isSuccessful = false )");

        var newFirstName = baseResponse.getData().split(" ")[0];
        var newLastName = baseResponse.getData().split(" ")[1];

        Assert.assertEquals(newFirstName, request.getFirstName(),
                "Requested first name and responded first name do not match");
        Assert.assertEquals(newLastName, request.getLastName(),
                "Requested last name and responded last name do not match");
    }

    @AfterClass
    public void cleanUp() {
        DatabaseUtility.updateUser("Srdjan", "Filipovic");
    }
}