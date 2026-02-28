package ge.paso22.concurrencylimitingviaredisson.exception;

import java.time.LocalDateTime;
import lombok.Builder;

@Builder
public record Error(String message, String errorCode, LocalDateTime date, String path) {}
