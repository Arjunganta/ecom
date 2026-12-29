package org.arihans.ecom.model;

public record CheckoutResponse(long orderId, OrderStatus status, String message) {}
