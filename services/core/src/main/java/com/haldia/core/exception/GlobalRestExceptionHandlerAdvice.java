package com.haldia.core.exception;

import com.haldia.common.dto.base.ApiErrorRes;
import com.haldia.common.exceptionHandler.DateFormatException;
import com.haldia.common.exceptionHandler.PermissionDeniedException;
import com.haldia.common.exceptionHandler.ResourceNotFoundException;
import com.haldia.common.exceptionHandler.ResponseEntityErrorBuilder;
import com.haldia.common.exceptionHandler.ValidationException;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalRestExceptionHandlerAdvice {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFoundException(
            final ResourceNotFoundException exception, HttpServletResponse response) {

        final ApiErrorRes apiErrorRes =
                new ApiErrorRes(
                        HttpStatus.NOT_FOUND.value(),
                        exception.getCause() != null ? exception.getCause()
                                .getLocalizedMessage() : "",
                        exception.getErrors());
        log.error("ResourceNotFoundException occurred: {}", exception.getMessage(), exception);
        return ResponseEntityErrorBuilder.build(apiErrorRes, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Object> handleValidationException(
            ValidationException exception,
            HttpServletResponse response) {

        final ApiErrorRes apiErrorRes =
                new ApiErrorRes(
                        HttpStatus.BAD_REQUEST.value(),
                        exception.getCause() != null ? exception.getCause()
                                .getLocalizedMessage() : "",
                        exception.getErrors());
        return ResponseEntityErrorBuilder.build(apiErrorRes, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler({DateFormatException.class})
    public ResponseEntity<Object> handleDateFormatException(
            final DateFormatException exception,HttpServletResponse response) {
        log.error("DateFormatException occurred: {}", exception.getMessage(), exception);

        ApiErrorRes.ErrorRes errorRes = new ApiErrorRes.ErrorRes("Wrong date");
        final ApiErrorRes apiErrorRes =
                new ApiErrorRes(
                        HttpStatus.BAD_REQUEST.value(),
                        exception.getMessage(),
                        Arrays.asList(errorRes)
                );
        return ResponseEntityErrorBuilder.build(apiErrorRes, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler({Exception.class})
    public ResponseEntity<Object> handleInternalServerError(
            final Exception exception) {
        log.error("Unhandled exception occurred: {}", exception.getMessage(), exception);
        final ApiErrorRes apiErrorRes =
                new ApiErrorRes(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        "Something went wrong.",
                        new ArrayList<>());
        return ResponseEntityErrorBuilder.build(apiErrorRes, HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler({PermissionDeniedException.class})
    public ResponseEntity<Object> handlePermissionDeniedException(
            final PermissionDeniedException permissionDeniedException,HttpServletResponse response) {
        log.error("PermissionDeniedException occurred: {}", permissionDeniedException.getMessage(), permissionDeniedException);
        final ApiErrorRes apiErrorRes =
                new ApiErrorRes(
                        HttpStatus.FORBIDDEN.value(),
                        permissionDeniedException.getCause()!=null?permissionDeniedException.getCause().getLocalizedMessage():"",
                        permissionDeniedException.getErrors());
        return ResponseEntityErrorBuilder.build(apiErrorRes, HttpStatus.FORBIDDEN);
    }


}
