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

import java.util.ArrayList;
import java.util.List;

import static api.specifications.ParkingZoneRequestSpecification.*;
import static utility.RandomUtility.generateRandomNumber;
import static utility.RandomUtility.generateRandomParkingZoneName;

public class ParkingZoneNegativeTests extends BaseAdminTest {

    private final List<Integer> parkingZoneIds = new ArrayList<>();
    private ParkingZone createdParkingZone;

    @BeforeClass
    public void init() {
        createdParkingZone = DatabaseUtility.createParkingZone();
    }

    @Test
    public void createNewParkingZoneWithEmptyName() {
        var price = generateRandomNumber(0, 200);

        CreateParkingZoneRequest request = new CreateParkingZoneRequest("", price);
        RequestSpecification requestSpecification = generateCreateZoneSpecification(request);
        Response response = ParkingZoneService.createNewParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        if(baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            parkingZoneIds.add(baseResponse.getData().getId());
        }

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Parking zone was created despite empty name ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone name is required",
                "Message for invalid name was not returned");
    }

    @Test
    public void createNewParkingZoneWithNegativePrice() {
        var zoneName = generateRandomParkingZoneName();

        CreateParkingZoneRequest request = new CreateParkingZoneRequest(zoneName, -50);
        RequestSpecification requestSpecification = generateCreateZoneSpecification(request);
        Response response = ParkingZoneService.createNewParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        if(baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            parkingZoneIds.add(baseResponse.getData().getId());
        }

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Parking zone was created despite negative price ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone price must be >= 0",
                "Message for invalid price was not returned");
    }

    @Test
    public void createNewParkingZoneWithTooLongNameTest() {
        var zoneName = "a".repeat(51);
        var price = generateRandomNumber(0, 200);

        CreateParkingZoneRequest request = new CreateParkingZoneRequest(zoneName, price);
        RequestSpecification requestSpecification = generateCreateZoneSpecification(request);
        Response response = ParkingZoneService.createNewParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        if(baseResponse.getIsSuccessful() && baseResponse.getData() != null) {
            parkingZoneIds.add(baseResponse.getData().getId());
        }

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Parking zone was created despite too long name ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone name must have less than 50 characters",
                "Message for too long name was not returned");
    }

    @Test
    public void deleteParkingZoneWithInvalidIdTest() {
        RequestSpecification requestSpecification = generateDeleteZoneSpecification(-1);
        Response response = ParkingZoneService.deleteParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code is not 200");

        BaseResponse<Boolean> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Operation was successful despite parking zone with provided id doesn't exist");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone not found",
                "Not found error was not returned");
    }

    @Test
    public void getParkingZoneByIdTest() {
        RequestSpecification requestSpecification = generateGetZoneByIdSpecification(-1);
        Response response = ParkingZoneService.getParkingZoneById(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Operation was successful despite invalid id");
        Assert.assertNull(baseResponse.getData(),
                "Returned data is not null");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone not found",
                "Not found message was not returned");
    }

    @Test
    public void updateParkingZoneWithInvalidIdTest() {
        var zoneName = generateRandomParkingZoneName();
        var price = generateRandomNumber(0, 200);

        UpdateParkingZoneRequest request = new UpdateParkingZoneRequest(-1, zoneName, price);
        RequestSpecification requestSpecification = generateUpdateZoneSpecification(request);
        Response response = ParkingZoneService.updateParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Update was successful despite invalid zone id ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone not found",
                "Not found message was not returned");
    }

    @Test
    public void updateParkingZoneWithEmptyNameTest() {
        var price = generateRandomNumber(0, 200);

        UpdateParkingZoneRequest request = new UpdateParkingZoneRequest(createdParkingZone.getId(), "", price);
        RequestSpecification requestSpecification = generateUpdateZoneSpecification(request);
        Response response = ParkingZoneService.updateParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Update was successful despite empty zone name ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone name is required",
                "Error message for empty parking zone name was not returned");
    }

    @Test
    public void updateParkingZoneWithTooLongNameTest() {
        var zoneName = "A".repeat(51);
        var price = generateRandomNumber(0, 200);

        UpdateParkingZoneRequest request = new UpdateParkingZoneRequest(createdParkingZone.getId(), zoneName, price);
        RequestSpecification requestSpecification = generateUpdateZoneSpecification(request);
        Response response = ParkingZoneService.updateParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Update was successful despite long zone name ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Parking zone name is too long",
                "Error message for long parking zone name was not returned");
    }

    @Test
    public void updateParkingZoneWithNegativePriceTest() {
        var zoneName = generateRandomParkingZoneName();
        var price = generateRandomNumber(-200, -1);

        UpdateParkingZoneRequest request = new UpdateParkingZoneRequest(createdParkingZone.getId(), zoneName, price);
        RequestSpecification requestSpecification = generateUpdateZoneSpecification(request);
        Response response = ParkingZoneService.updateParkingZone(requestSpecification);

        Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                "Status code was not 200");

        BaseResponse<ParkingZone> baseResponse = response.as(new TypeRef<>() {});

        Assert.assertFalse(baseResponse.getIsSuccessful(),
                "Update was successful despite negative price ( isSuccessful = false )");
        Assert.assertEquals(baseResponse.getMessages().getFirst(), "Price cannot be negative",
                "Error message for negative parking zone price was not returned");
    }

    @AfterClass
    public void cleanUp() {
        for( int id : parkingZoneIds ) {
            RequestSpecification requestSpecification = generateDeleteZoneSpecification(id);
            Response response = ParkingZoneService.deleteParkingZone(requestSpecification);

            Assert.assertEquals(response.getStatusCode(), StatusCodes.SUCCESS,
                    "Status code was not 200 when deleting parking zone in ParkingZoneNegativeTests");

            BaseResponse<Boolean> baseResponse = response.as(new TypeRef<>() {});

            Assert.assertTrue(baseResponse.getIsSuccessful(),
                    "There was an error deleting parking zone in ParkingZoneNegativeTests");
        }

        DatabaseUtility.deleteParkingZone(createdParkingZone.getId());
    }
}