package tests.base;

import api.constants.StatusCodes;
import api.dtos.requests.LoginRequest;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.TokenObject;
import api.services.AuthService;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import static api.specifications.AuthRequestSpecification.generateLoginSpecification;
import static config.ConfigProvider.*;
import static utility.TokenUtility.setTokens;

public class BaseAdminTest {

    @BeforeClass
    public void loginAdmin() {
        LoginRequest request = new LoginRequest(ADMIN_EMAIL, ADMIN_PASSWORD, true);
        RequestSpecification specification = generateLoginSpecification(request);
        Response response = AuthService.login(specification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error logging user ( base admin test )");

        BaseResponse<TokenObject> baseResponse = response.as(new TypeRef<>() {});
        var accessToken = baseResponse.getData().getAccessToken();
        var refreshToken = baseResponse.getData().getRefreshToken();
        setTokens(accessToken, refreshToken);
    }
}