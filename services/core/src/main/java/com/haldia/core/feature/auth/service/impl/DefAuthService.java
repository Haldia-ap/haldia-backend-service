package com.haldia.core.feature.auth.service.impl;

import com.haldia.common.enums.AuthStatus;
import com.haldia.common.exceptionHandler.ExceptionUtils;
import com.haldia.core.feature.auth.contracts.request.RegisterRequest;
import com.haldia.core.feature.auth.contracts.request.VerifyOtpRequest;
import com.haldia.core.feature.auth.contracts.response.LoginRequest;
import com.haldia.core.feature.auth.contracts.response.LoginResponse;
import com.haldia.core.feature.auth.contracts.response.UserRegisterResponse;
import com.haldia.core.feature.auth.contracts.response.VerifyOtpResponse;
import com.haldia.core.feature.auth.service.AuthService;
import com.haldia.core.security.JwtUtil;
import com.haldia.db.contracts.entities.auth.AuthUserEntity;
import com.haldia.db.contracts.interfaces.auth.AuthUserRepository;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class DefAuthService implements AuthService {

  @Autowired
  private AuthUserRepository authUserRepository;

  @Autowired
  private UserDetailsService userDetailsService;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private JwtUtil jwtUtil;

  @Override
  public UserRegisterResponse register(RegisterRequest request) {
    String token = UUID.randomUUID()
                        .toString();
    AuthUserEntity authUser = authUserRepository.findByUsername(request.getUsername()).orElse(new AuthUserEntity());

    if(AuthStatus.OnBoarded.equals(authUser.getStatus())){
      throw ExceptionUtils.validationException("User already registered with username: " + request.getUsername());
    }
    authUser.setStatus(AuthStatus.Pending);
    authUser.setUsername(request.getUsername());
    authUser.setEmployeeId(request.getEmployeeId());
    authUser.setDeviceToken(request.getDeviceToken());
    authUser.setValidationToken(token);
    authUser.setPassword(passwordEncoder.encode("Password@123")); // Default password, should be changed later
    authUser.setRole("USER");
    authUserRepository.save(authUser);

    UserRegisterResponse response = new UserRegisterResponse();
    response.setAuthId(authUser.getId());
    response.setToken(token);
    response.setMessage("OTP sent to registered mobile number.");
    return response;
  }

  @Override
  public VerifyOtpResponse verifyOtp(VerifyOtpRequest request) {
    AuthUserEntity authUser = authUserRepository.findByValidationToken(request.getToken())
                                                .orElseThrow(() -> ExceptionUtils.resourceNotFoundException("Invalid token"));
    if (request.getOtp() == null || !request.getOtp()
                                            .equalsIgnoreCase("123456")) {
      ExceptionUtils.validationException("Invalid OTP");
    }

    UserDetails userDetails = userDetailsService.loadUserByUsername(authUser.getUsername());
    String accessToken = jwtUtil.generateToken(userDetails);

    VerifyOtpResponse response = VerifyOtpResponse.builder()
                                                  .authId(authUser.getId())
                                                  .accessToken(accessToken)
                                                  .message("OTP verified successfully.")
                                                  .role(authUser.getRole())
                                                  .build();
    return response;
  }

  @Override
  public LoginResponse login(LoginRequest request) {
    AuthUserEntity authUser = authUserRepository.findByUsername(request.getUsername())
                                                .orElseThrow(() -> ExceptionUtils.resourceNotFoundException(
                                              "User not found with username: " + request.getUsername()));
    String token = UUID.randomUUID()
                       .toString();
    authUser.setValidationToken(token);
    authUserRepository.save(authUser);
    return LoginResponse.builder()
                        .authId(authUser.getId())
                        .token(token)
                        .message("OTP sent to registered mobile number.")
                        .build();

  }
}
