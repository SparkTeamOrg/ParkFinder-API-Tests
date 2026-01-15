package tests.vehicle_model;

import api.constants.StatusCodes;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.VehicleBrand;
import api.dtos.responses.data_objects.VehicleModel;
import api.services.VehicleModelService;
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

import static api.specifications.VehicleModelRequestSpecification.*;
import static utility.RandomUtility.generateRandomNumber;
import static utility.RandomUtility.generateRandomVehicleModelName;

public class VehicleModelPositiveTests extends BaseAdminTest {

    private VehicleBrand vehicleBrand;
    private int deletionVehicleModelId;

    @BeforeClass
    public void init() {
        vehicleBrand = DatabaseUtility.createVehicleBrand();
        deletionVehicleModelId = DatabaseUtility.createVehicleModel(vehicleBrand.getId()).getId();
    }

    @Test
    public void createVehicleModelTest() {
        String vehicleModelName = generateRandomVehicleModelName();
        VehicleModel request = new VehicleModel(vehicleBrand.getId(), vehicleModelName);
        RequestSpecification requestSpecification = generateCreateVehicleModelSpecification(request);
        Response response = VehicleModelService.createVehicleModel(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<VehicleModel> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error creating vehicle brand ( isSuccessful = false )");

        VehicleModel createdModel = baseResponse.getData();

        Assert.assertEquals(createdModel.getBrandId(), request.getBrandId(),
                "Model doesn't belong to requested brand");
        Assert.assertEquals(createdModel.getName(), request.getName(),
                "Model doesn't have requested name");
    }

    @Test
    public void deleteVehicleModelTest() {
        RequestSpecification requestSpecification = generateDeleteVehicleModelSpecification(deletionVehicleModelId);
        Response response = VehicleModelService.deleteVehicleModel(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<Integer> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error deleting vehicle model ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getData(), deletionVehicleModelId,
                "Requested and responded vehicle model id for deletion do not match");
    }

    @Test
    public void getVehicleModelsByBrandId() {
        int vehicleBrandId = generateRandomNumber(1, 10);
        RequestSpecification requestSpecification = generateGetVehicleModelsByBrandIdSpecification(vehicleBrandId);
        Response response = VehicleModelService.getVehicleModelsByBrandId(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<List<VehicleModel>> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting vehicle models by brand id ( isSuccessful = false )");

        List<VehicleModel> vehicleModels = baseResponse.getData();

        for (VehicleModel model : vehicleModels) {
            System.out.println(model.getId() + " " + model.getName() + " " + model.getBrandId());
            Assert.assertEquals(model.getBrandId(), vehicleBrandId,
                    "Model with name: " + model.getName() + " doesn't have requested brand id");
        }
    }

    @AfterClass
    public void cleanUp() {
        DatabaseUtility.deleteVehicleBrand(vehicleBrand.getId());
    }
}