package tests.login;

import api.services.AuthService;
import api.constants.StatusCodes;
import api.dtos.requests.LoginRequest;
import api.dtos.responses.BaseResponse;
import data_providers.LoginDataProvider;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static api.specifications.AuthRequestSpecification.generateLoginSpecification;
import static config.ConfigProvider.*;

public class LoginNegativeTests {

    @Test(dataProvider = "invalidEmailData", dataProviderClass = LoginDataProvider.class)
    public void invalidEmailTest(String email, String password, Boolean adminApp) {
        LoginRequest request = new LoginRequest(email, password, adminApp);
        RequestSpecification specification = generateLoginSpecification(request);
        Response response = AuthService.login(specification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200 ( " + email + " )");

        BaseResponse<?> baseResponse = response.as(BaseResponse.class);

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Login was successful despite invalid email ( " + email + " )");
        Assert.assertNull(baseResponse.getData(),
                "Response data is not null ( " + email + " )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "User with the provided E-mail address does not exist.",
                "Error message for invalid email was not returned ( " + email + " )");
    }

    @Test(dataProvider = "invalidPasswordData", dataProviderClass = LoginDataProvider.class)
    public void invalidPasswordTest(String email, String password, Boolean adminApp) {
        LoginRequest request = new LoginRequest(email, password, adminApp);
        RequestSpecification specification = generateLoginSpecification(request);
        Response response = AuthService.login(specification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200 ( " + email + " )");

        BaseResponse<?> baseResponse = response.as(BaseResponse.class);

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Login was successful despite invalid password ( " + email + " )");
        Assert.assertNull(baseResponse.getData(),
                "Response data is not null ( " + email + " )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Invalid password. Please try again.",
                "Error message for invalid password was not returned ( " + email + " )");
    }

    @Test
    public void loginToUserAppWithAdministratorCredentialsTest() {
        LoginRequest request = new LoginRequest(ADMIN_EMAIL, ADMIN_PASSWORD, false);
        RequestSpecification specification = generateLoginSpecification(request);
        Response response = AuthService.login(specification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200");

        BaseResponse<?> baseResponse = response.as(BaseResponse.class);

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Login was successful despite using admin credentials for user application");
        Assert.assertNull(baseResponse.getData(),
                "Response data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "No user found with the provided credentials",
                "Error message for invalid login attempt was not returned");
    }

    @Test
    public void loginToAdminAppWithUserCredentials() {
        LoginRequest request = new LoginRequest(USER_EMAIL, USER_PASSWORD, true);
        RequestSpecification specification = generateLoginSpecification(request);
        Response response = AuthService.login(specification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200");

        BaseResponse<?> baseResponse = response.as(BaseResponse.class);

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Login was successful despite using user credentials for admin application");
        Assert.assertNull(baseResponse.getData(),
                "Response data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "No administrator found with the provided credentials",
                "Error message for invalid login attempt was not returned");
    }
}