package org.arihans.ecom.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.arihans.ecom.model.ErrorResponse;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<?> handleProductNotFound(ProductNotFoundException productNotFoundException){
       return  ResponseEntity.status(HttpStatus.NOT_FOUND).body(productNotFoundException.getMessage());
    }

    @ExceptionHandler(ProductSaveException.class)
    public ResponseEntity<?> handleProductSaveIssue(ProductSaveException productSaveException){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(productSaveException.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataAccessException(DataIntegrityViolationException dataIntegrityViolationException){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Please check the request and try again");
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<String> handleDataAccessException(DataAccessException dataAccessException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please check the request and try again");
    }

    @ExceptionHandler({HttpRequestMethodNotSupportedException.class, NoResourceFoundException.class})
    public ResponseEntity<ErrorResponse> handleMethodNotSupportedException(Exception exception, HttpServletRequest request){
        ErrorResponse error = new ErrorResponse(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Please check the URL",
                exception.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
