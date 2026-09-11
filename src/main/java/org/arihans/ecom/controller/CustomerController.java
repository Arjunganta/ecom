package org.arihans.ecom.controller;

import org.arihans.ecom.model.Customer;
import org.arihans.ecom.model.LoginResponseDTO;
import org.arihans.ecom.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/customer/register")
    public ResponseEntity<Long> register(@RequestBody @Validated Customer customer){
            return ResponseEntity.status(HttpStatus.CREATED).body(customerService.registerCustomer(customer));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Validated Customer customer){
        return ResponseEntity.status(HttpStatus.OK).body(customerService.login(customer));
    }
}
