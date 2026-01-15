package tests.vehicle_brand;

import api.constants.StatusCodes;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.VehicleBrand;
import api.services.VehicleBrandService;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import tests.base.BaseAdminTest;
import utility.DatabaseUtility;

import java.util.List;

import static api.specifications.VehicleBrandRequestSpecification.*;
import static api.specifications.VehicleBrandRequestSpecification.generateGetAllVehicleBrandsSpecification;
import static utility.RandomUtility.generateRandomVehicleBrandName;

public class VehicleBrandPositiveTests extends BaseAdminTest {

    private VehicleBrand testVehicleBrand;
    private int vehicleBrandIdForDelete;

    @BeforeClass
    public void init() {
        testVehicleBrand = DatabaseUtility.createVehicleBrand();
        vehicleBrandIdForDelete = DatabaseUtility.createVehicleBrand().getId();
    }

    @Test
    public void createVehicleBrandTest() {
        String brandName = generateRandomVehicleBrandName();
        RequestSpecification requestSpecification = generateCreateVehicleBrandSpecification(brandName);
        Response response = VehicleBrandService.createVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error creating vehicle brand ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getData(), brandName,
                "Requested and responded brand name do not match");
    }

    @Test
    public void deleteVehicleBrandTest() {
        RequestSpecification requestSpecification = generateDeleteVehicleBrandSpecification(vehicleBrandIdForDelete);
        Response response = VehicleBrandService.deleteVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<Integer> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error deleting vehicle brand ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getData(), vehicleBrandIdForDelete,
                "Requested and responded vehicle brand id for delete do not match");
        Assert.assertEquals(baseResponse.getMessages().getFirst(),
                "Vehicle brand deleted successfully");
    }

    @Test
    public void getAllVehicleBrandTest() {
        RequestSpecification requestSpecification = generateGetAllVehicleBrandsSpecification();
        Response response = VehicleBrandService.getAllVehicleBrands(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<List<VehicleBrand>> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting all brands ( isSuccessful = false )");

        List<VehicleBrand> vehicleBrands = baseResponse.getData();

        if(vehicleBrands.isEmpty()) {

            VehicleBrand createdVehicleBrand = DatabaseUtility.createVehicleBrand();

            requestSpecification = generateGetAllVehicleBrandsSpecification();
            response = VehicleBrandService.getAllVehicleBrands(requestSpecification);

            baseResponse = response.as(new TypeRef<>() {});

            Assert.assertTrue(baseResponse.getIsSuccessful(),
                    "There was an error getting all brands ( isSuccessful = false )");

            vehicleBrands = baseResponse.getData();

            Assert.assertFalse(vehicleBrands.isEmpty(),
                    "Despite created vehicle brand, empty list was returned");
            Assert.assertEquals(vehicleBrands.getFirst().getId(), createdVehicleBrand.getId(),
                    "Created vehicle brand was not returned");
        }
    }

    @Test
    public void getVehicleBrandByIdTest() {
        RequestSpecification requestSpecification = generateGetVehicleBrandByIdSpecification(testVehicleBrand.getId());
        Response response = VehicleBrandService.getVehicleBrandById(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<VehicleBrand> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting vehicle brand ( isSuccessful = false )");

        VehicleBrand actualVehicleBrand = baseResponse.getData();

        Assert.assertEquals(actualVehicleBrand.getId(), testVehicleBrand.getId(),
                "Requested and returned vehicle brand id do not match");
        Assert.assertEquals(actualVehicleBrand.getName(), testVehicleBrand.getName(),
                "Requested and returned vehicle brand name do not match");
    }

    @Test
    public void updateVehicleBrandTest() {
        String newBrandName = generateRandomVehicleBrandName();

        VehicleBrand vehicleBrandForUpdate = new VehicleBrand(testVehicleBrand.getId(), newBrandName);
        RequestSpecification requestSpecification = generateUpdateVehicleBrandSpecification(vehicleBrandForUpdate);
        Response response = VehicleBrandService.updateVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<VehicleBrand> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error updating vehicle brand ( isSuccessful = false )");

        VehicleBrand updatedVehicleBrand = baseResponse.getData();

        Assert.assertEquals(updatedVehicleBrand.getId(), testVehicleBrand.getId(),
                "Requested and responded vehicle brand id for update do not match");
        Assert.assertEquals(updatedVehicleBrand.getName(), newBrandName,
                "Vehicle brand name was not changed correctly");
    }

    @AfterClass
    public void cleanUp() {
        DatabaseUtility.deleteVehicleBrand(vehicleBrandIdForDelete);
        DatabaseUtility.deleteVehicleBrand(testVehicleBrand.getId());
    }
}