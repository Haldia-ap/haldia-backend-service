package com.haldia.db.contracts.entities.user;

import com.haldia.db.contracts.entities.base.BaseEntity;
import java.time.LocalDateTime;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employee_zone_in_out_details")
public class EmployeeZoneInOutDetails extends BaseEntity {
  @Id
  private String id;
  private String employeeAuthId;
  private String zoneId;
  private double latitude;
  private double longitude;
  private LocalDateTime inTime;
  private LocalDateTime outTime;
}
