package org.arihans.ecom.service;

import org.arihans.ecom.model.Cart;
import org.arihans.ecom.model.CartItem;
import org.arihans.ecom.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(@Autowired CartRepository cartRepository){
         this.cartRepository = cartRepository;
    }

    public String addCartItems(Long customerId,CartItem cartItem){
       Long cartId = cartRepository.fetchCart(customerId);
       if(cartId==null){
           cartId = cartRepository.createCart(customerId);
       }
       cartItem.setCartId(cartId);
      int itemCount = cartRepository.addToCart(cartItem);
    return String.valueOf(itemCount).concat(" Added item to cart successfully");
    }
}
