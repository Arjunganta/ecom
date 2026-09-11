package org.arihans.ecom.model;

import lombok.Data;

import java.util.List;

@Data
public class Cart {
        private Long cartId;
        private Long customerId;
        private List<CartItem> items;   // one cart, many items
    }



