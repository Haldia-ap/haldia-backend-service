package com.haldia.core.feature.zones.contracts.response;

import lombok.Data;

@Data
public class ZoneEmployeeAssigneeDetails {
  private String employeeId;
  private String employeeAuthId;
  private String employeeName;
  private String department;
  private String roles;
  private String shiftStartTime;
  private String shiftEndTime;
}
