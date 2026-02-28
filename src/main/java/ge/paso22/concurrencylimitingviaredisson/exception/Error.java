package ge.paso22.concurrencylimitingviaredisson.exception;

import java.time.LocalDateTime;
import lombok.Getter;

@Getter
public class AppException {

  private final String message;

  private final ErrorCode errorCode;

  private final LocalDateTime date;

  public AppException(String message, ErrorCode errorCode) {
    this.errorCode = errorCode;
    this.message = message;
    this.date = LocalDateTime.now();
  }
}
