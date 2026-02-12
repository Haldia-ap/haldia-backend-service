package com.haldia.core.feature.auth.contracts.response;

import lombok.Data;

@Data
public class LoginRequest {
  private String username;
  private String deviceToken;
}
