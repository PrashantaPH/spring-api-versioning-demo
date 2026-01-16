
package com.demo.apiversioning.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.accept.InvalidApiVersionException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.OffsetDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    public record ApiError(
            String timestamp,
            int status,
            String errorCode,
            String message,
            String method,
            String path
    ) {}

    @ExceptionHandler(InvalidApiVersionException.class)
    public ResponseEntity<ApiError> handleInvalidApiVersion(HttpServletRequest request, InvalidApiVersionException ex) {
        log.error("Invalid API Version: {} at {}", ex.getMessage(), request.getRequestURI());

        ApiError apiError = new ApiError(
                OffsetDateTime.now().toString(),
                HttpStatus.BAD_REQUEST.value(),
                "INVALID_API_VERSION",
                ex.getReason(),
                request.getMethod(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiError);
    }
}
