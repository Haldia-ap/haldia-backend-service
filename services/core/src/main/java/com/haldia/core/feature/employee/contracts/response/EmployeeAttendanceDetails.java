package com.haldia.core.feature.employee.contracts.response;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EmployeeAttendanceDetails {
  private String employeeId;
  private String attendanceId;
  private LocalDateTime checkInTime;
  private LocalDateTime checkOutTime;
  private double latitudeCheckIn;
  private double latitudeCheckOut;
  private double longitudeCheckIn;
  private double longitudeCheckOut;
}
