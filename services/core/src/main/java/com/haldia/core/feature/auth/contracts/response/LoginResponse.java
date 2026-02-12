package com.haldia.core.feature.auth.contracts.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
  private String authId;
  private String token;
  private String message;

}