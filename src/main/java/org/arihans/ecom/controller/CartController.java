package org.arihans.ecom.controller;

import org.arihans.ecom.model.AuthenticatedUser;
import org.arihans.ecom.model.Cart;
import org.arihans.ecom.model.CartItem;
import org.arihans.ecom.service.CartService;
import org.arihans.ecom.util.CurrentUserProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {

    @Autowired
    CartService cartService;

    @Autowired
    CurrentUserProvider currentUserProvider;

    @PostMapping("/addToCart")
    public ResponseEntity<?> addCartItems(@RequestBody CartItem cartItem){
        AuthenticatedUser currentUser = currentUserProvider.getCurrentUser();
        Long customerId = currentUser.getCustomerId();
        String response = cartService.addCartItems(customerId,cartItem);
      return  ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
