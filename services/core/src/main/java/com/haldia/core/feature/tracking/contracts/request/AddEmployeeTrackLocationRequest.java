package com.haldia.core.feature.tracking.contracts.request;

import lombok.Data;

@Data
public class AddEmployeeTrackLocationRequest {

    private String employeeAuthId;
    private double latitude;
    private double longitude;
    private String zoneId;
}
