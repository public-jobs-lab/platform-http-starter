package io.github.publicjobslab.platform.http.error;

import io.github.publicjobslab.platform.http.response.ApiErrorMessages;
import io.github.publicjobslab.platform.http.response.ApiErrorResponse;
import io.github.publicjobslab.platform.http.response.ApiResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public final class SpringMvcExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNoResourceFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiErrorResponse(
                ApiResponseStatus.ERROR,
                ApiErrorMessages.RESOURCE_NOT_FOUND
            ));
    }
}