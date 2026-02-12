package com.haldia.core.feature.employee.contracts.request;


import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EmployeeAttendanceRequest {
  private String attendanceId;
  private String employeeAuthId;
  private LocalDateTime timestamp;
  private double latitude;
  private double longitude;
}
