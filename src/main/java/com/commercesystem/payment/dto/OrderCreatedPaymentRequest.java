package com.commercesystem.payment.dto;

import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class OrderCreatedPaymentRequest {

    private Long orderId;
    private BigDecimal amount;
}
