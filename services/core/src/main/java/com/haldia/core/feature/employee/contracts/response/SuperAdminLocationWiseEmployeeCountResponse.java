package com.haldia.core.feature.employee.contracts.response;

import lombok.Data;

@Data
public class SuperAdminLocationWiseEmployeeCountResponse {
  private String zoneId;
  private String zoneName;
  private Integer employeeCount;
}
