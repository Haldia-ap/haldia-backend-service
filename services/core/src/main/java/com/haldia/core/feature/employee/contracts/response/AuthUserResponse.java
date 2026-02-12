package com.haldia.core.feature.employee.contracts.response;

import lombok.Data;

@Data
public class AuthUserResponse {
  private String id;
  private String deviceId;
  private String role;
}
