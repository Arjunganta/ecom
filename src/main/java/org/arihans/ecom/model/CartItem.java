package org.arihans.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class CartItem {
    private Long cartId;
    private Long productId;
    private Integer quantity;
}
