package org.arihans.ecom.model;

import lombok.Data;

@Data
public class CheckOut {
    private Long addressId;
    private String paymentMethod;
}
