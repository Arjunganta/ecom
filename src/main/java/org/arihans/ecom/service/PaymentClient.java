package org.arihans.ecom.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.arihans.ecom.model.PaymentRequest;
import org.arihans.ecom.model.PaymentResponse;
import org.arihans.ecom.model.PaymentStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;

@Component
public class PaymentClient {

    private final RestClient paymentRestClient;

    public PaymentClient(RestClient paymentRestClient) {
        this.paymentRestClient = paymentRestClient;
    }

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    public PaymentResponse charge(String orderId, BigDecimal amount) {
        return paymentRestClient.post()
                .uri("/payments")
                .body(new PaymentRequest(orderId, amount))
                .retrieve()
                .body(PaymentResponse.class);
    }

    public PaymentResponse paymentFallback(String orderId, BigDecimal amount, Throwable ex) {
        return new PaymentResponse(null, orderId, amount, PaymentStatus.FAILED);
    }
}
