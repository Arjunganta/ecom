package org.arihans.ecom.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthenticatedUser {

    private String email;
    private String role;
    private Long customerId;

}
