package tests.user_update;

import api.services.AuthService;
import api.constants.StatusCodes;
import api.dtos.requests.UpdateUserRequest;
import data_providers.UpdateDataProvider;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;
import tests.base.BaseUserTest;

import static api.specifications.AuthRequestSpecification.generateUpdateSpecification;

public class UserUpdateNegativeTests extends BaseUserTest {

    @Test(dataProvider = "invalidUpdateInputs", dataProviderClass = UpdateDataProvider.class)
    public void invalidUserUpdateTest(String firstName, String lastName) {
        UpdateUserRequest request = new UpdateUserRequest(firstName, lastName);
        RequestSpecification requestSpecification = generateUpdateSpecification(request);
        Response response = AuthService.updateUser(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Bad request status code was not returned");

        String firstNameErrorMessage = response.jsonPath().getString("errors.FirstName[0]");
        String lastNameErrorMessage = response.jsonPath().getString("errors.LastName[0]");

        Assert.assertEquals(firstNameErrorMessage, "The first name must start with an uppercase letter and contain only lowercase alphabetic characters.",
                "Validation error for the first name was not returned");
        Assert.assertEquals(lastNameErrorMessage, "The last name must start with an uppercase letter and contain only lowercase alphabetic characters.",
                "Validation error for the last name was not returned");
    }

    @Test
    public void emptyFirstNameAndLastNameTest() {
        UpdateUserRequest request = new UpdateUserRequest("", "");
        RequestSpecification requestSpecification = generateUpdateSpecification(request);
        Response response = AuthService.updateUser(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Bad request status code was not returned");

        String firstNameErrorMessage = response.jsonPath().getString("errors.FirstName[0]");
        String lastNameErrorMessage = response.jsonPath().getString("errors.LastName[0]");

        Assert.assertEquals(firstNameErrorMessage, "First name is required.",
                "Validation error for the first name was not returned");
        Assert.assertEquals(lastNameErrorMessage, "Last name is required.",
                "Validation error for the last name was not returned");
    }
}
