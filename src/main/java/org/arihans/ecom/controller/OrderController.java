package org.arihans.ecom.controller;

import org.arihans.ecom.model.AuthenticatedUser;
import org.arihans.ecom.model.CheckOut;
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
    public ResponseEntity<List<Long>> checkOut(@RequestBody CheckOut checkOut){
        AuthenticatedUser authenticatedUser = currentUserProvider.getCurrentUser();
        Long customerId = authenticatedUser.getCustomerId();
       List<Long> orderIdList= orderService.checkOut(checkOut,customerId);
       return  ResponseEntity.status(HttpStatus.CREATED).body(orderIdList);

    }
}
