package api.dtos.requests;

import api.dtos.responses.data_objects.VehicleModel;

public class UpdateVehicleModelRequest extends VehicleModel {

    private int id;

    public UpdateVehicleModelRequest() {}

    public UpdateVehicleModelRequest(int brandId, String name, int id) {
        super(brandId, name);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}