package org.arihans.ecom.model;

public enum OrderStatus {
    PENDING("Pending"),
    PAID("Paid"),
    PAYMENT_FAILED("Payment Failed"),
    PAYMENT_PENDING("Payment Pending");

    private final String label;
    OrderStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
}
