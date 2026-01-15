package tests.vehicle_brand;

import api.constants.StatusCodes;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.VehicleBrand;
import api.services.VehicleBrandService;
import data_providers.VehicleBrandDataProvider;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import tests.base.BaseAdminTest;
import utility.DatabaseUtility;

import static api.specifications.VehicleBrandRequestSpecification.*;
import static utility.RandomUtility.generateRandomString;
import static utility.RandomUtility.generateRandomVehicleBrandName;

public class VehicleBrandNegativeTests extends BaseAdminTest {

    private VehicleBrand testVehicleBrand;

    @BeforeClass
    public void init() {
        testVehicleBrand = DatabaseUtility.createVehicleBrand();
    }

    @Test
    public void getVehicleBrandWithInvalidIdTest() {
        RequestSpecification requestSpecification = generateGetVehicleBrandByIdSpecification(-1);
        Response response = VehicleBrandService.getVehicleBrandById(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<?> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Operation was successful despite invalid vehicle brand id ( isSuccessful = false )");
        Assert.assertNull(baseResponse.getData(),
                "Returned data was not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Brand with provided id doesn't exist",
                "Message for invalid brand id was not returned");
    }

    @Test
    public void deleteVehicleBrandWithInvalidIdTest() {
        RequestSpecification requestSpecification = generateDeleteVehicleBrandSpecification(-1);
        Response response = VehicleBrandService.deleteVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<?> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Operation was successful despite invalid vehicle brand id");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Brand with provided id doesn't exist",
                "Message for invalid vehicle brand id was not returned");
    }

    @Test
    public void createVehicleBrandWithEmptyNameTest() {
        RequestSpecification requestSpecification = generateCreateVehicleBrandSpecification("");
        Response response = VehicleBrandService.createVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Status code was not 400");

        String errorMessage = response.jsonPath().getString("errors.name[0]");

        Assert.assertEquals(errorMessage, "The name field is required.",
                "Error message for empty brand name was not returned");
    }

    @Test
    public void createVehicleBrandWithTooLongNameTest() {
        String brandName = generateRandomString(51);
        RequestSpecification requestSpecification = generateCreateVehicleBrandSpecification(brandName);
        Response response = VehicleBrandService.createVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Status code was not 400");

        String errorMessage = response.jsonPath().getString("errors.name[0]");

        Assert.assertEquals(errorMessage, "The brand name is too long.",
                "Error message for too long brand name was not returned");
    }

    @Test
    public void createVehicleBrandWithExistingNameTest() {
        //first-request
        String brandName = generateRandomVehicleBrandName();;
        RequestSpecification firstRequestSpecification = generateCreateVehicleBrandSpecification(brandName);
        Response firstResponse = VehicleBrandService.createVehicleBrand(firstRequestSpecification);

        Assert.assertEquals(firstResponse.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error creating vehicle brand in first request");

        //second request
        RequestSpecification secondRequestSpecification = generateCreateVehicleBrandSpecification(brandName);
        Response secondResponse = VehicleBrandService.createVehicleBrand(secondRequestSpecification);

        Assert.assertEquals(secondResponse.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<?> baseResponse = secondResponse.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Operation was successful despite duplicate name insert ( isSuccessful = true )");
        Assert.assertNull(baseResponse.getData(),
                "Returned data field is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Brand name already exists",
                "Error message for duplicate insert was not returned or doesn't match expected");
    }

    @Test(dataProvider = "invalidBrandNames", dataProviderClass = VehicleBrandDataProvider.class)
    public void updateVehicleBrandWithInvalidNameTest(String brandName) {
        VehicleBrand vehicleBrandForUpdate = new VehicleBrand(testVehicleBrand.getId(), brandName);
        RequestSpecification requestSpecification = generateUpdateVehicleBrandSpecification(vehicleBrandForUpdate);
        Response response = VehicleBrandService.updateVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.BAD_REQUEST,
                "Status code was not 400");

        String errorMessage = response.jsonPath().getString("errors.Name[0]");

        Assert.assertEquals(errorMessage, "Brand name must be between 2 and 50 characters.",
                "Error message for invalid brand name was not returned");
    }

    @AfterClass
    public void cleanUp() {
        DatabaseUtility.deleteVehicleBrand(testVehicleBrand.getId());
    }
}