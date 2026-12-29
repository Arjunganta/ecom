package org.arihans.ecom.model;


import java.math.BigDecimal;

public record PaymentResponse(
        Long paymentId,
        String orderId,
        BigDecimal amount,
        PaymentStatus status) {
}
