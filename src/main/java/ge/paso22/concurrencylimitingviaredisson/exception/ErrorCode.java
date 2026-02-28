package ge.paso22.concurrencylimitingviaredisson.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {
  TOO_MANY_REQUESTS("Too many concurrent requests was detected on the same resource"),
  COULD_NOT_ACQUIRED_PERMIT("There was a system problem during acquiring permit from semaphore");

  private final String message;

  ErrorCode(String message) {
    this.message = message;
  }
}
