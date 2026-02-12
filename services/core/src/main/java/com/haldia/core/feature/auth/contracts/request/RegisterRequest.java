package com.haldia.core.feature.auth.contracts.request;

import lombok.Data;

@Data
public class RegisterRequest {
  private String employeeId;
  private String username;
  private String deviceToken;
}
