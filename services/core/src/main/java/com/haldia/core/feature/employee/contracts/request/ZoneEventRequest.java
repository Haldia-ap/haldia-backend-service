package com.haldia.core.feature.employee.contracts.request;

import lombok.Data;

@Data
public class ZoneEventRequest {
  private String employeeAuthId;
  private double latitude;
  private double longitude;
  private String zoneId;
}
