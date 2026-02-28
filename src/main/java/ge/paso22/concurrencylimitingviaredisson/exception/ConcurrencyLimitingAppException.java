package ge.paso22.concurrencylimitingviaredisson.exception;

public class ConcurrenyLimitingAppException extends RuntimeException {

  private ErrorCode errorCode;

  public ConcurrenyLimitingAppException(String message) {
    super(message);
  }
}
