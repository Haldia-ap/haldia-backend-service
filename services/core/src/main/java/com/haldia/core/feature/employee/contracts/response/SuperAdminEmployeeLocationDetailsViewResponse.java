package com.haldia.core.feature.employee.contracts.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class SuperAdminEmployeeLocationDetailsViewResponse {
  private String employeeAuthId;
  private String employeeName;
    private LocalDateTime inTime;
    private double latitude;
  private double longitude;
  private String role;
  private String employeeId;
}
