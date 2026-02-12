package com.haldia.db.contracts.entities.user;

import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employee_attendance")
public class EmployeeAttendanceEntity {
  @Id
  private String id;
  private String employeeAuthId;
  private LocalDateTime checkInTime;
  private LocalDateTime checkOutTime;
  private double latitudeCheckIn;
  private double latitudeCheckOut;
  private double longitudeCheckIn;
  private double longitudeCheckOut;
}
