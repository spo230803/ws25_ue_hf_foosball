package at.spengergasse.fussball.exceptions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
class GlobalExceptionHandler
{
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);


    @ExceptionHandler(ServiceException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    ProblemDetail onServiceException(ServiceException ex)
    {
        log.warn("[404 NOT_FOUND] ServiceException: {}", ex.getMessage());

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        problemDetail.setDetail(ex.getMessage());
        return problemDetail;
    }


    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    ProblemDetail onValidation(IllegalArgumentException ex)
    {

        log.warn("[400 BAD_REQUEST] Domein Not good {} ({})",
                ex.getMessage(), ex.getClass().getSimpleName());

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setDetail(ex.getMessage());

        return problemDetail;
    }


    // 400 BAD_REQUEST - DTO Validation (@Valid)
    // ---------------------------------
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    ProblemDetail onDtoValidation(MethodArgumentNotValidException ex)
    {
        // Extract first validation error
        // e.g. "title: must not be blank"
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .orElse("Validation failed");

        // Log with field count for context
        int errorCount = ex.getBindingResult().getFieldErrors().size();
        log.warn("[400 BAD_REQUEST] DTO validation failed: {} (total {} validation error(s))",
                msg, errorCount);

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setDetail(msg);
        return problemDetail;
    }


    // 400 BAD_REQUEST - JPA Bean Validation
    // ---------------------------------
    @ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    ProblemDetail onEntityValidation(jakarta.validation.ConstraintViolationException ex)
    {
        // Extract first constraint violation
        // e.g. "title: must not be blank"
        String msg = ex.getConstraintViolations().stream()
                .findFirst()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .orElse("Validation failed");

        // Log with violation count for context
        int violationCount = ex.getConstraintViolations().size();
        log.warn("[400 BAD_REQUEST] Entity validation failed: {} (total {} violation(s))",
                msg, violationCount);

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setDetail(msg);
        return problemDetail;
    }


    // 500 INTERNAL_SERVER_ERROR - Catch-all for Unexpected Exceptions
    // ---------------------------------
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    ProblemDetail onUnexpectedException(Exception ex)
    {
        // CRITICAL: Log full stack trace with exception type for debugging
        // This should trigger alerts in production monitoring
        log.error("[500 INTERNAL_SERVER_ERROR] Unexpected exception of type {}: {}",
                ex.getClass().getName(), ex.getMessage(), ex);

        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);

        // SECURITY: Don't expose internal details to client in production
        // Only show generic message
        problemDetail.setDetail("An unexpected error occurred. Please contact support.");

        // Optional: In development, you might want to expose more details
        // problemDetail.setDetail(ex.getMessage());

        return problemDetail;
    }
}
