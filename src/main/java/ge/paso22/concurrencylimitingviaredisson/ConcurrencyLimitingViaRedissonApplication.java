package ge.paso22.concurrencylimitingviaredisson;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ConcurrencyLimitingViaRedissonApplication {

  public static void main(String[] args) {
    SpringApplication.run(ConcurrencyLimitingViaRedissonApplication.class, args);
  }
}
