package ge.paso22.concurrencylimitingviaredisson.exception;

import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.TOO_MANY_REQUESTS;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ConcurrencyLimitingExceptionHandler {

  @ExceptionHandler(ConcurrencyLimitingAppException.class)
  ResponseEntity<Error> handleTooManyRequestException(
      ConcurrencyLimitingAppException ex, HttpServletRequest request) {
    ResponseEntity.BodyBuilder responseEntityBuilder = getResponseEntityBuilderWithStatusCode(ex);

    Error error =
        Error.builder()
            .message(ex.getMessage())
            .errorCode(ex.getErrorCode().name())
            .path(request.getRequestURI())
            .date(LocalDateTime.now())
            .build();

    return responseEntityBuilder.body(error);
  }

  private ResponseEntity.BodyBuilder getResponseEntityBuilderWithStatusCode(
      ConcurrencyLimitingAppException ex) {
    if (ex.getErrorCode() == ErrorCode.TOO_MANY_REQUESTS) {
      return ResponseEntity.status(TOO_MANY_REQUESTS);
    }

    return ResponseEntity.status(INTERNAL_SERVER_ERROR);
  }
}
