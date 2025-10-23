package ve.com.telefonica.testservice.dto;

import lombok.Data;

@Data
public class GeographicAddress {
    private String streetName;
    private String buildingName;
    private String suburb;
    private String locality;
    private String parish;
    private String city;
    private String stateOrProvince;
    private String addressDetail;
}
