package com.haldia.common.exceptionHandler;


import com.haldia.common.dto.base.ApiErrorRes;
import java.util.ArrayList;
import java.util.List;

public class ExceptionUtils {
    public static ResourceNotFoundException resourceNotFoundException(String errorMsg) {
        List<ApiErrorRes.ErrorRes> errors = new ArrayList<>();
        errors.add(new ApiErrorRes.ErrorRes(errorMsg));
        return new ResourceNotFoundException("resource not found ", errors);
    }

    public static ValidationException validationException(String msg) {
        List<ApiErrorRes.ErrorRes> errors = new ArrayList<>();
        errors.add(new ApiErrorRes.ErrorRes(msg));
        throw new ValidationException("validation failed", errors);
    }

    public static PermissionDeniedException permissionDeniedException(String msg) {
        List<ApiErrorRes.ErrorRes> errors = new ArrayList<>();
        errors.add(new ApiErrorRes.ErrorRes(msg));
        throw new PermissionDeniedException("permission denied", errors);
    }
}
