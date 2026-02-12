package com.haldia.common.exceptionHandler;

import com.haldia.common.dto.base.ApiErrorRes;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
@Data
@AllArgsConstructor

public class ValidationException extends RuntimeException{
    private String message;
    private List<ApiErrorRes.ErrorRes> errors;
}
