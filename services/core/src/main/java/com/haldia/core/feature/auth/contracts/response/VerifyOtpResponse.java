package com.haldia.core.feature.auth.contracts.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VerifyOtpResponse {
  private String message;
  private String authId;
  private String accessToken;
  private String role;

}