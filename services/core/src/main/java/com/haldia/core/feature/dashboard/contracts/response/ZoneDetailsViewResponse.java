package com.haldia.core.feature.dashboard.contracts.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ZoneDetailsViewResponse {
  private String employeeAuthId;
  private String employeeName;
    private LocalDateTime inTime;
    private double latitude;
  private double longitude;
  private String role;
  private String employeeId;
}
