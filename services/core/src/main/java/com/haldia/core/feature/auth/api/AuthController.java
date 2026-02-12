package com.haldia.core.feature.auth.api;

import com.haldia.common.dto.base.ApiSuccessRes;
import com.haldia.core.feature.auth.contracts.request.RegisterRequest;
import com.haldia.core.feature.auth.contracts.request.VerifyOtpRequest;
import com.haldia.core.feature.auth.contracts.response.LoginRequest;
import com.haldia.core.feature.auth.contracts.response.LoginResponse;
import com.haldia.core.feature.auth.contracts.response.UserRegisterResponse;
import com.haldia.core.feature.auth.contracts.response.VerifyOtpResponse;
import com.haldia.core.feature.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
@Slf4j
public class AuthController {

  @Autowired
  private AuthService authService;

  @GetMapping
  public String hello() {
    return "Hello from Auth Service";
  }

  @PostMapping("/register")
  public ResponseEntity<ApiSuccessRes<UserRegisterResponse>> registerUser(@RequestBody @Valid RegisterRequest request) {
    log.info("Receive request register in controller");
    UserRegisterResponse response = authService.register(request);
    return new ResponseEntity<>(ApiSuccessRes.<UserRegisterResponse>builder()
                                             .data(response)
                                             .build(), HttpStatus.OK);
  }

  @PostMapping("/verify-otp")
  public ResponseEntity<ApiSuccessRes<VerifyOtpResponse>> verifyOtp(@RequestBody @Valid VerifyOtpRequest request) {
    log.info("Receive request verifyOtp OTP in controller");
    VerifyOtpResponse response = authService.verifyOtp(request);
    return new ResponseEntity<>(ApiSuccessRes.<VerifyOtpResponse>builder().data(response).build(), HttpStatus.OK);
  }

  @PostMapping("/login")
  public ResponseEntity<ApiSuccessRes<LoginResponse>> login(@RequestBody @Valid LoginRequest request) {
    log.info("Receive request verifyOtp OTP in controller");
    LoginResponse response = authService.login(request);
    return new ResponseEntity<>(ApiSuccessRes.<LoginResponse>builder().data(response).build(), HttpStatus.OK);
  }

}
