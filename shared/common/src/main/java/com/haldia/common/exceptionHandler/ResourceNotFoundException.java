package com.haldia.common.exceptionHandler;

import com.haldia.common.dto.base.ApiErrorRes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Getter
@AllArgsConstructor
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    private static final long serialVersionUID = 1070811287938077103L;

    private String message;

    private Throwable cause;

    private List<ApiErrorRes.ErrorRes> errors;

    public ResourceNotFoundException(String message, List<ApiErrorRes.ErrorRes> errors) {
        this.message = message;
        this.errors = errors;
    }

}
