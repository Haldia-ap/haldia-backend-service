package com.haldia.db.contracts.entities.user;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class EmployeeLocationReport {
  private String zoneId;
  private String zoneName;
  private LocalDateTime inTime;
  private LocalDateTime outTime;
}
