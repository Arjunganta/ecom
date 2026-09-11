package org.arihans.ecom.model;

import lombok.Data;

@Data
public class Customer {
    private Long customerId;
    private String name;
    private String email;
    private String password;

}
