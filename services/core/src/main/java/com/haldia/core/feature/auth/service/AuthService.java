package com.haldia.core.feature.auth.service;

import com.haldia.core.feature.auth.contracts.request.RegisterRequest;
import com.haldia.core.feature.auth.contracts.request.VerifyOtpRequest;
import com.haldia.core.feature.auth.contracts.response.LoginRequest;
import com.haldia.core.feature.auth.contracts.response.LoginResponse;
import com.haldia.core.feature.auth.contracts.response.UserRegisterResponse;
import com.haldia.core.feature.auth.contracts.response.VerifyOtpResponse;

public interface AuthService {

  UserRegisterResponse register(RegisterRequest request);

  VerifyOtpResponse verifyOtp(VerifyOtpRequest request);

  LoginResponse login(LoginRequest request);
}
