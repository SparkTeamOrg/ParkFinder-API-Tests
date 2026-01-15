package api.dtos.responses.data_objects;

import com.fasterxml.jackson.annotation.JsonInclude;

public class VehicleModel {

    private int brandId;
    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private int id;

    public VehicleModel() {}

    public VehicleModel(int brandId, String name) {
        this.brandId = brandId;
        this.name = name;
    }

    public int getBrandId() {
        return brandId;
    }

    public void setBrandId(int brandId) {
        this.brandId = brandId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
