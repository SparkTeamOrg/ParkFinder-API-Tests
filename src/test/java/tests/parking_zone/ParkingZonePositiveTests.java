package tests.parking_zone;

import api.constants.StatusCodes;
import api.dtos.requests.CreateParkingZoneRequest;
import api.dtos.requests.UpdateParkingZoneRequest;
import api.dtos.responses.BaseResponse;
import api.dtos.responses.data_objects.ParkingZone;
import api.services.ParkingZoneService;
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

import static api.specifications.ParkingZoneRequestSpecification.*;
import static utility.RandomUtility.generateRandomNumber;
import static utility.RandomUtility.generateRandomParkingZoneName;

public class ParkingZonePositiveTests extends BaseAdminTest {

    private int createdParkingZoneId;
    private int deletionParkingZoneId;
    private ParkingZone parkingZone;

    @BeforeClass
    public void init() {
        parkingZone = DatabaseUtility.createParkingZone();
        deletionParkingZoneId = DatabaseUtility.createParkingZone().getId();
    }

    @Test
    public void createParkingZoneTest() {
        var zoneName = generateRandomParkingZoneName();
        var price = generateRandomNumber(0, 200);

        CreateParkingZoneRequest request = new CreateParkingZoneRequest(zoneName, price);
        RequestSpecification requestSpecification = generateCreateZoneSpecification(request);
        Response response = ParkingZoneService.createNewParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});
        ParkingZone createdParkingZone = baseResponse.getData();
        createdParkingZoneId = createdParkingZone.getId();

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error creating parking zone ( isSuccessful = false )");
        Assert.assertEquals(createdParkingZone.getName(), request.getName(),
                "Invalid parking zone name returned");
        Assert.assertEquals(createdParkingZone.getPrice(), request.getPrice(),
                "Invalid parking zone price returned");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone created successfully",
                "Invalid message for successful create");
    }

    @Test
    public void updateParkingZoneTest() {
        var newZoneName = generateRandomParkingZoneName();
        var newPrice = generateRandomNumber(0, 200);

        UpdateParkingZoneRequest request = new UpdateParkingZoneRequest(parkingZone.getId(), newZoneName, newPrice);
        RequestSpecification requestSpecification = generateUpdateZoneSpecification(request);
        Response response = ParkingZoneService.updateParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error updating parking zone ( isSuccessful = false )");

        ParkingZone updatedParkingZone = baseResponse.getData();

        Assert.assertEquals(updatedParkingZone.getId(), parkingZone.getId(),
                "Returned parking zone id and created parking zone id do not match");
        Assert.assertEquals(updatedParkingZone.getName(), request.getName(),
                "Returned parking zone name and requested name do not match");
        Assert.assertEquals(updatedParkingZone.getPrice(), request.getPrice(),
                "Returned parking zone price and requested price do not match");
    }

    @Test
    public void deleteParkingZoneTest() {
        RequestSpecification requestSpecification = generateDeleteZoneSpecification(deletionParkingZoneId);
        Response response = ParkingZoneService.deleteParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code is not 200");

        BaseResponse<Boolean> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error deleting parking zone ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone deleted successfully",
                "Invalid message for successful deletion");
    }

    @Test
    public void getAllParkingZonesTest() {
        RequestSpecification requestSpecification = generateGetAllZonesSpecification();
        Response response = ParkingZoneService.getAllParkingZones(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<List<ParkingZone>> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting all parking zones");

        List<ParkingZone> parkingZones = baseResponse.getData();

        if(!parkingZones.isEmpty()) {

            var randomIndex = generateRandomNumber(0, parkingZones.size() - 1);
            var parkingZoneFromList = parkingZones.get(randomIndex);

            BaseResponse<ParkingZone> getParkingZoneBaseResponse = DatabaseUtility.getParkingZoneById(parkingZoneFromList.getId());

            Assert.assertTrue(getParkingZoneBaseResponse.getIsSuccessful(),
                    "There was an error getting parking zone with random id");

            ParkingZone retrievedParkingZone = getParkingZoneBaseResponse.getData();

            Assert.assertEquals(parkingZoneFromList.getName(), retrievedParkingZone.getName(),
                    "Parking zone name from parking zone list and retrieved name do not match");
            Assert.assertEquals(parkingZoneFromList.getPrice(), retrievedParkingZone.getPrice(),
                    "Parking zone price from parking zone list and retrieved name do not match");
        }
    }

    @Test
    public void getParkingZoneByIdTest() {
        RequestSpecification requestSpecification = generateGetZoneByIdSpecification(parkingZone.getId());
        Response response = ParkingZoneService.getParkingZoneById(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertTrue(baseResponse.getIsSuccessful(),
                "There was an error getting parking zone ( isSuccessful = false )");

        ParkingZone retreivedParkingZone = baseResponse.getData();

        Assert.assertEquals(retreivedParkingZone.getId(), parkingZone.getId(),
                "Created zone id and retrieved zone id do not match");
        Assert.assertEquals(retreivedParkingZone.getName(), parkingZone.getName(),
                "Created zone name and retrieved zone name do not match");
        Assert.assertEquals(retreivedParkingZone.getPrice(), parkingZone.getPrice(),
                "Created zone price and retrieved zone price do not match");
    }

    @AfterClass
    public void cleanUp() {
        DatabaseUtility.deleteParkingZone(createdParkingZoneId);
        DatabaseUtility.deleteParkingZone(parkingZone.getId());
    }
}