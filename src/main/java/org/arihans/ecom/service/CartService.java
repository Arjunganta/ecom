package org.arihans.ecom.service;

import org.arihans.ecom.model.Cart;
import org.arihans.ecom.model.CartItem;
import org.arihans.ecom.model.Customer;
import org.arihans.ecom.repository.CartRepository;
import org.arihans.ecom.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductService productService;

    public CartService(@Autowired CartRepository cartRepository,ProductService productService,AddressService addressService){
         this.cartRepository = cartRepository;
         this.productService = productService;
    }

    public String addCartItems(Long customerId,CartItem cartItem){
       long cartId = cartRepository.fetchCart(customerId).
               orElseGet(()->cartRepository.createCart(customerId));
       cartItem.setCartId(cartId);
      long stock =  productService.getProduct(cartItem.getProductId()).getStock();
      if(stock<=0){
          throw new RuntimeException("Out of stock");
      }
      int itemCount = cartRepository.addToCart(cartItem);
    return String.valueOf(itemCount).concat(" Added item to cart successfully");
    }
}
