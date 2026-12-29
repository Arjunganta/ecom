package org.arihans.ecom.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


import java.math.BigDecimal;

public record PaymentRequest(@NotNull  String orderId, @NotNull  @Positive BigDecimal amount) {
}
