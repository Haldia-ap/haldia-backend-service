package com.haldia.db.contracts.entities.user;

import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employee_track_location")
public class EmployeeTrackLocationEntity {
  @Id
  private String id;
    private String employeeAuthId;
    private String zoneId;
    private double latitude;
    private double longitude;
    private LocalDateTime trackedAt;
}
