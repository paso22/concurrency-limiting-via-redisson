package ge.paso22.concurrencylimitingviaredisson.exception;

import lombok.Getter;

@Getter
public class ConcurrencyLimitingAppException extends RuntimeException {

  private ErrorCode errorCode;

  public ConcurrencyLimitingAppException(String message) {
    super(message);
  }

  public ConcurrencyLimitingAppException(String message, ErrorCode errorCode) {
    this.errorCode = errorCode;
    super(message);
  }

  public static ConcurrencyLimitingAppException tooManyRequests() {
    return new ConcurrencyLimitingAppException(
        ErrorCode.TOO_MANY_REQUESTS.getMessage(), ErrorCode.TOO_MANY_REQUESTS);
  }

  public static ConcurrencyLimitingAppException permitCouldNotAcquired() {
    return new ConcurrencyLimitingAppException(
        ErrorCode.COULD_NOT_ACQUIRED_PERMIT.getMessage(), ErrorCode.COULD_NOT_ACQUIRED_PERMIT);
  }
}
