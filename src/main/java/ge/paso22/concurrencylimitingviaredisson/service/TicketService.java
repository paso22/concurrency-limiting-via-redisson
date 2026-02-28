package ge.paso22.concurrencylimitingviaredisson.service;

import ge.paso22.concurrencylimitingviaredisson.exception.ConcurrencyLimitingAppException;
import jakarta.annotation.PostConstruct;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RPermitExpirableSemaphore;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketService {

  private final RedissonClient redissonClient;

  private static final String CONCURRENCY_LIMITER_SEMAPHORE_NAME = "limiter";

  private static final int MAX_NUMBER_OF_PERMITS = 5;

  @PostConstruct
  void initSemaphore() {
    RPermitExpirableSemaphore semaphore =
        redissonClient.getPermitExpirableSemaphore(CONCURRENCY_LIMITER_SEMAPHORE_NAME);
    semaphore.trySetPermits(MAX_NUMBER_OF_PERMITS);
  }

  public void buyTicket() {
    RPermitExpirableSemaphore semaphore =
        redissonClient.getPermitExpirableSemaphore(CONCURRENCY_LIMITER_SEMAPHORE_NAME);
    int permits = semaphore.availablePermits();
    log.info("available permits = {}", permits);

    String permitId = "";
    try {
      permitId = semaphore.tryAcquire(0, TimeUnit.SECONDS);

      if (permitId == null) {
        log.error("Too many simultaneous requests detected!!!");
        throw ConcurrencyLimitingAppException.tooManyRequests();
      }

      log.info("permit with id - {} was acquired", permitId);
    } catch (InterruptedException ex) {
      log.error("exception during acquiring permit from semaphore - thread interruption detected");
      throw ConcurrencyLimitingAppException.permitCouldNotAcquired();
    }

    log.info("******Buying tickets");

    log.info("releasing permit - {}", permitId);
    boolean released = semaphore.tryRelease(permitId);
    if (!released) {
      log.warn("permit with id - {} could not be released successfully", permitId);
    }
  }
}
