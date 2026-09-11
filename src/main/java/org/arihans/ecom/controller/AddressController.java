package org.arihans.ecom.controller;

import org.arihans.ecom.model.Adressess;
import org.arihans.ecom.model.AuthenticatedUser;
import org.arihans.ecom.service.AddressService;
import org.arihans.ecom.util.CurrentUserProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AddressController {

    @Autowired
    AddressService addressService;

    @Autowired
    CurrentUserProvider currentUserProvider;

    @PostMapping("/adress")
    public ResponseEntity<String> addAdress(@RequestBody  Adressess adressess){
       AuthenticatedUser authenticatedUser = currentUserProvider.getCurrentUser();
       Long customerId = authenticatedUser.getCustomerId();
       adressess.setCustomerId(customerId);
        String response =  addressService.addAddress(adressess);
      return  ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
