package org.arihans.ecom.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Payment(Long id, String orderId, BigDecimal amount,
                    PaymentStatus PaymentStatus, LocalDateTime createdAt) {
}
