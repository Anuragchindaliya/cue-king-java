package com.cue_king.cueking.common.exception;

import com.cue_king.cueking.common.response.ErrorDetail;
import com.cue_king.cueking.common.response.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException ex) {
        return ResponseEntity.badRequest().body(
                ErrorResponse.builder()
                        .success(false)
                        .error(new ErrorDetail(ex.getCode(), ex.getMessage()))
                        .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        return ResponseEntity.internalServerError().body(
                ErrorResponse.builder()
                        .success(false)
                        .error(new ErrorDetail("GEN_001", ex.getMessage()))
                        .build()
        );
    }
}
