package api.constants;

public class EndpointPaths {

    //auth
    public static final String AUTH_LOGIN = "/auth/login";
    public static final String AUTH_UPDATE = "/auth/update";

    //images
    public static final String GET_IMAGE = "/image/profileImage";
    public static final String UPLOAD_IMAGE = "/image/upload";
    public static final String DELETE_IMAGE = "/image/delete";

    //parking zone
    public static final String GET_ALL_PARKING_ZONES = "/parking-zone/all";
    public static final String GET_PARKING_ZONE_BY_ID = "/parking-zone/{id}";
    public static final String CREATE_NEW_PARKING_ZONE = "/parking-zone/new";
    public static final String UPDATE_PARKING_ZONE = "/parking-zone/update";
    public static final String DELETE_PARKING_ZONE = "/parking-zone/delete/{id}";

    //vehicle brand
    public static final String GET_VEHICLE_BRAND_BY_ID = "/vehicle-brand/GetById";
    public static final String GET_ALL_VEHICLE_BRANDS = "/vehicle-brand/GetAll";
    public static final String CREATE_VEHICLE_BRAND = "/vehicle-brand/AddBrand";
    public static final String UPDATE_VEHICLE_BRAND = "/vehicle-brand/UpdateBrand";
    public static final String DELETE_VEHICLE_BRAND = "/vehicle-brand/DeleteBrand";

    //vehicle model
    public static final String GET_VEHICLE_MODEL_BY_ID = "/vehicle-model/GetById";
    public static final String GET_VEHICLE_MODELS_BY_BRAND_ID = "/vehicle-model/GetByBrandId/{brandId}";
    public static final String CREATE_VEHICLE_MODEL = "/vehicle-model/AddVehicleModel";
    public static final String UPDATE_VEHICLE_MODEL = "/vehicle-model/UpdateVehicleModel";
    public static final String DELETE_VEHICLE_MODEL = "/vehicle-model/DeleteVehicleModel";
}