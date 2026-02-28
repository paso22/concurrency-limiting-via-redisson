package ge.paso22.concurrencylimitingviaredisson;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import ge.paso22.concurrencylimitingviaredisson.exception.ConcurrencyLimitingAppException;
import ge.paso22.concurrencylimitingviaredisson.exception.ErrorCode;
import ge.paso22.concurrencylimitingviaredisson.service.TicketService;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class ConcurrencyLimitingViaRedissonApplicationTests {

  @Test
  void contextLoads() {}

  @Autowired private TicketService ticketService;

  @Test
  void testConcurrentRequests() throws Exception {
    AtomicInteger tooManyRequestExceptionsCount = new AtomicInteger();
    AtomicInteger passed = new AtomicInteger();
    int threadCount = 10;
    CountDownLatch latch = new CountDownLatch(1);
    List<CompletableFuture<Void>> futures = new ArrayList<>();

    for (int i = 0; i < threadCount; i++) {
      futures.add(
          CompletableFuture.runAsync(
              () -> {
                try {
                  latch.await();
                  ticketService.buyTicket();
                  passed.getAndIncrement();
                } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
                } catch (ConcurrencyLimitingAppException ex) {
                  if (ex.getErrorCode() == ErrorCode.TOO_MANY_REQUESTS) {
                    tooManyRequestExceptionsCount.getAndIncrement();
                  }
                }
              }));
    }

    latch.countDown();
    CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

    log.info("passed - {}", passed);
    log.info("failed - {}", tooManyRequestExceptionsCount);
    assertThat(tooManyRequestExceptionsCount.get()).isEqualTo(5);
  }
}
