package org.arihans.ecom.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItem {

    private Long orderItemId,orderId,productId;
    private Integer quantity;
    private BigDecimal unitPrice;

}
