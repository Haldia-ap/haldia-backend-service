package com.haldia.common.dto.base;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiErrorRes {

  private final LocalDateTime timestamp;

  private int code;
  private String message;

  private String debugMessage;

  private List<ErrorRes> errors;

  private ApiErrorRes() {
    timestamp = LocalDateTime.now();
  }

  public ApiErrorRes(int code, String debugMessage, List<ErrorRes> errors) {
    this.code = code;
    this.timestamp = LocalDateTime.now();
    this.errors = errors;
    this.debugMessage = debugMessage;
  }

  @Getter
  @Setter
  @AllArgsConstructor
  public static class ErrorRes {
    private String message;
  }
}
