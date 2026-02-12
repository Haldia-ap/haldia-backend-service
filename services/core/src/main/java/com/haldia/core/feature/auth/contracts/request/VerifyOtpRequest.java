package com.haldia.core.feature.auth.contracts.request;

import lombok.Data;

@Data
public class VerifyOtpRequest {
  private String token;
  private String otp;
  private boolean signup;
}
