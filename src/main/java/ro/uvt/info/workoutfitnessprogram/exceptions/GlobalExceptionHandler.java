package ro.uvt.info.workoutfitnessprogram.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public record ApiError(String timestamp, int status, String error, String message) {
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegalArgument(IllegalArgumentException ex) {
        String msg = ex.getMessage() != null ? ex.getMessage() : "Resource not found";
        ApiError body = new ApiError(Instant.now().toString(), 404, "Not Found", msg);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleGenericException(Exception ex) {
        String msg = ex.getMessage() != null ? ex.getMessage() : "Invalid request";
        ApiError body = new ApiError(Instant.now().toString(), 400, "Bad Request", msg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }
}