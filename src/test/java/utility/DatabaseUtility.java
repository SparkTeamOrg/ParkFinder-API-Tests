package utility;

import api.constants.StatusCodes;
import api.dtos.requests.CreateParkingZoneRequest;
import api.dtos.requests.UpdateUserRequest;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.ParkingZone;
import api.dtos.responses.data_objects.VehicleBrand;
import api.dtos.responses.data_objects.VehicleModel;
import api.services.*;
import io.restassured.common.mapper.TypeRef;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.io.File;
import java.net.URLConnection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static api.specifications.AuthRequestSpecification.generateUpdateSpecification;
import static api.specifications.ImageRequestSpecification.generateGetImageSpecification;
import static api.specifications.ImageRequestSpecification.generateUploadImageSpecification;
import static api.specifications.ParkingZoneRequestSpecification.*;
import static api.specifications.VehicleBrandRequestSpecification.*;
import static api.specifications.VehicleModelRequestSpecification.generateCreateVehicleModelSpecification;
import static api.specifications.VehicleModelRequestSpecification.generateGetVehicleModelsByBrandIdSpecification;
import static utility.ImageUtility.getImage;
import static utility.RandomUtility.*;

public class DatabaseUtility {

    public static ParkingZone createParkingZone() {
        var zoneName = generateRandomParkingZoneName();
        var price = generateRandomNumber(0, 200);

        CreateParkingZoneRequest request = new CreateParkingZoneRequest(zoneName, price);
        RequestSpecification requestSpecification = generateCreateZoneSpecification(request);
        Response response = ParkingZoneService.createNewParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error creating parking zone");

        return baseResponse.getData();
    }

    public static void deleteParkingZone(int id) {
        RequestSpecification requestSpecification = generateDeleteZoneSpecification(id);
        Response response = ParkingZoneService.deleteParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error deleting parking zone in cleanup");
    }

    public static void uploadImage(String imageName) {
        File image = getImage(imageName);
        String mimeType = URLConnection.guessContentTypeFromName(image.getName());
        RequestSpecification requestSpecification = generateUploadImageSpecification(image, mimeType);
        Response response = ImageService.uploadProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error uploading image for test preparation");
    }

    public static String getProfileImage() {
        RequestSpecification requestSpecification = generateGetImageSpecification();
        Response response = ImageService.getProfileImage(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code for getting deleted image is not 200");

        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting deleted profile image ( isSuccessful = false )");

        return baseResponse.getData();
    }

    public static BaseResponse<ParkingZone> getParkingZoneById(int id) {
        RequestSpecification requestSpecification = generateGetZoneByIdSpecification(id);
        Response response = ParkingZoneService.getParkingZoneById(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Response status code for getting parking zone is not 200");

        return response.as(new TypeRef<>() {});
    }

    public static VehicleBrand createVehicleBrand() {
        String brandName = generateRandomVehicleBrandName();
        RequestSpecification requestSpecification = generateCreateVehicleBrandSpecification(brandName);
        Response response = VehicleBrandService.createVehicleBrand(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error creating vehicle brand");

        RequestSpecification getAllRequestSpecification = generateGetAllVehicleBrandsSpecification();
        Response getResponse = VehicleBrandService.getAllVehicleBrands(getAllRequestSpecification);

        Assert.assertEquals(getResponse.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error getting all brands");

        BaseResponse<List<VehicleBrand>> baseResponse = getResponse.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting all brands ( isSuccessful = false )");

        Optional<VehicleBrand> result =  baseResponse
                .getData()
                .stream()
                .filter(el -> Objects.equals(el.getName(), brandName))
                .findFirst();

        return result.orElse(null);
    }

    public static void deleteVehicleBrand(int id) {
        RequestSpecification requestSpecification = generateDeleteVehicleBrandSpecification(id);
        Response response = VehicleBrandService.deleteVehicleBrand(requestSpecification);
        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error deleting vehicle brand in cleanup");
    }

    public static void updateUser(String firstName, String lastName) {
        UpdateUserRequest request = new UpdateUserRequest(firstName, lastName);
        RequestSpecification requestSpecification = generateUpdateSpecification(request);
        Response response = AuthService.updateUser(requestSpecification);
        BaseResponse<String> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error updating user ( status code was not 200 )");
    }

    public static VehicleModel createVehicleModel(int vehicleBrandId) {

        String vehicleModelName = generateRandomVehicleModelName();
        VehicleModel request = new VehicleModel(vehicleBrandId, vehicleModelName);
        RequestSpecification requestSpecification = generateCreateVehicleModelSpecification(request);
        Response response = VehicleModelService.createVehicleModel(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "There was an error creating vehicle model for test preparation");

        BaseResponse<VehicleModel> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error creating vehicle brand ( isSuccessful = false ) in test preparation");

        VehicleModel createdVehicleModel = baseResponse.getData();

        requestSpecification = generateGetVehicleModelsByBrandIdSpecification(vehicleBrandId);
        response = VehicleModelService.getVehicleModelsByBrandId(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<List<VehicleModel>> getBaseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting vehicle models by brand id ( isSuccessful = false )");

        List<VehicleModel> vehicleModels = getBaseResponse.getData();

        var result =  vehicleModels.stream().filter(m -> Objects.equals(m.getName(), createdVehicleModel.getName())).findFirst();

        return result.orElse(null);
    }
}