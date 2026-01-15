package tests.login;

import api.services.AuthService;
import api.constants.StatusCodes;
import api.dtos.requests.LoginRequest;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.TokenObject;
import data_providers.LoginDataProvider;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Test;

import static api.specifications.AuthRequestSpecification.generateLoginSpecification;
import static utility.TokenUtility.*;

public class LoginPositiveTests {

    @Test(dataProvider = "validLoginData", dataProviderClass = LoginDataProvider.class)
    public void userLoginTest(String email, String password, Boolean adminApp) {
        LoginRequest request = new LoginRequest(email, password, adminApp);
        RequestSpecification requestSpecification = generateLoginSpecification(request);
        Response response = AuthService.login(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code was not 200 ( " + email + " )");

        BaseResponse<TokenObject> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error logging user ( " + email + " )");

        TokenObject tokenObject = baseResponse.getData();

        Assert.assertEquals(baseResponse.getMessages().getFirst(), "User logged in successfully",
                "There is no message for successful login ( " + email + " )");
        Assert.assertTrue(validateToken(tokenObject.getAccessToken()),
                "Access token is not valid or expired ( " + email + " )");
        Assert.assertTrue(isValidBase64(tokenObject.getRefreshToken()),
                "Refresh token doesn't have valid base64 format ( " + email + " )");
    }
}
