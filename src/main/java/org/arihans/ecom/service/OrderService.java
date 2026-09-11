package org.arihans.ecom.service;

import org.arihans.ecom.model.CartItem;
import org.arihans.ecom.model.CheckOut;
import org.arihans.ecom.model.Order;
import org.arihans.ecom.repository.CartRepository;
import org.arihans.ecom.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;

    public OrderService(@Autowired CartRepository cartRepository, @Autowired OrderRepository orderRepository){
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
    }


    @Transactional
    public List<Long> checkOut(CheckOut checkOut,Long customerId){
        List<Long> orderIdList = new ArrayList<>();
        Long cartId =cartRepository.fetchCart(customerId);
       List<CartItem> cartItemList =cartRepository.fetchCartItems(cartId);

     int total =  cartItemList.stream().mapToInt(new ToIntFunction<CartItem>() {
           @Override
           public int applyAsInt(CartItem value) {
              return value.getQuantity();
           }
       }).sum();
     Map<Long,Long> productCountMap =cartItemList.stream().collect(Collectors.groupingBy(c->c.getProductId(),Collectors.counting()));

       for(CartItem cartItem : cartItemList) {
           Order order = new Order();
           order.setAddressId(checkOut.getAddressId());
           order.setCustomerId(customerId);
           order.setOrderDate(LocalDateTime.now());
           order.setStatus("Pending");
           order.setTotalAmount(new BigDecimal(100));


          orderIdList.add(orderRepository.save(order));
       }
      return orderIdList;
    }
}
