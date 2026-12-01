package uk.ac.westminster.products_api.exception;

import java.time.LocalDateTime;

// The JSON body returned for every handled error.
public record ErrorResponse(int status, String error, String message, LocalDateTime timestamp) {
}
