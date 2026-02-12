package com.haldia.common.exceptionHandler;

import com.haldia.common.dto.base.ApiErrorRes;
import com.haldia.common.payloads.ApiErrorsRes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseEntityErrorBuilder {

    public static ResponseEntity<Object> build(ApiErrorRes apiError, HttpStatus status) {
        return new ResponseEntity<>(ApiErrorsRes.<ApiErrorRes>builder().data(apiError).build(), status);
    }
}
