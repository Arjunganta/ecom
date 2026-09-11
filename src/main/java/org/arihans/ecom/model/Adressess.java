package org.arihans.ecom.model;

import lombok.Data;

@Data
public class Adressess {
    private long customerId;
    private String line1,city,state,pinCode;
}
