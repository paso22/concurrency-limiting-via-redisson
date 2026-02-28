package ge.paso22.concurrencylimitingviaredisson.controller;

import ge.paso22.concurrencylimitingviaredisson.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/tickets")
@RequiredArgsConstructor
public class TicketController {

  private final TicketService ticketService;

  @PostMapping("/buy")
  void buyTicket() {
    ticketService.buyTicket();
  }
}
