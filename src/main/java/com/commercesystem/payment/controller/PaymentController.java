package com.commercesystem.payment.controller;

import com.commercesystem.payment.dto.OrderCreatedPaymentRequest;
import com.commercesystem.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("order-created")
    public Long processPayment(@RequestBody OrderCreatedPaymentRequest request) {

        log.info("{}", request);

        try {
            log.info("Sleeping for 10 seconds");
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return paymentService.processPayment(
                request.getOrderId(),
                request.getAmount()
        );
    }

    @GetMapping("hello")
    public String welcomeMessage() {
        return "Welcome to Payment Service";
    }
}
