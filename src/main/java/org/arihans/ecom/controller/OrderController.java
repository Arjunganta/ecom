package org.arihans.ecom.controller;

import org.arihans.ecom.model.AuthenticatedUser;
import org.arihans.ecom.model.CheckOut;
import org.arihans.ecom.model.CheckoutResponse;
import org.arihans.ecom.service.OrderService;
import org.arihans.ecom.util.CurrentUserProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class OrderController {

    @Autowired
    OrderService orderService;

    @Autowired
    CurrentUserProvider currentUserProvider;

    @PostMapping("/checkOut")
    public ResponseEntity<CheckoutResponse> checkOut(@RequestBody CheckOut checkOut){
        AuthenticatedUser authenticatedUser = currentUserProvider.getCurrentUser();
        Long customerId = authenticatedUser.getCustomerId();
        CheckoutResponse result = orderService.checkOut(checkOut, customerId);

        HttpStatus httpStatus = switch (result.status()) {
            case PAID -> HttpStatus.CREATED;
            case PAYMENT_FAILED -> HttpStatus.PAYMENT_REQUIRED;
            default -> HttpStatus.SERVICE_UNAVAILABLE;
        };
        return ResponseEntity.status(httpStatus).body(result);
    }
}
