package com.haldia.core.feature.auth.contracts.response;

import lombok.Data;

@Data
public class UserRegisterResponse {
  private String authId;
  private String token;
  private String message;
}
