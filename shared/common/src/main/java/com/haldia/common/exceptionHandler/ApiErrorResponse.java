package com.haldia.common.exceptionHandler;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@JsonPropertyOrder({"code", "timestamp", "errors", "debugMessage"})
public class ApiErrorResponse {

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd hh:mm:ss")
    private final LocalDateTime timestamp;

    private int code;
    private String message;

    private String debugMessage;

    private List<ErrorRes> errors;

    public ApiErrorResponse(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Getter
    @Setter
    @AllArgsConstructor
    @JsonPropertyOrder({"message", "description"})
    public static class ErrorRes {
        private String message;
    }
}