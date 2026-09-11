package org.arihans.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponse {
    private LocalDateTime localDateTime;
    int status;
    String error;
    String message;
    String path;
}
