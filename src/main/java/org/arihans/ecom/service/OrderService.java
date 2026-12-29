package org.arihans.ecom.service;

import org.arihans.ecom.model.*;
import org.arihans.ecom.repository.CartRepository;
import org.arihans.ecom.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final PaymentClient paymentClient;
    private final TransactionTemplate transactionTemplate;

    public OrderService(CartRepository cartRepository, OrderRepository orderRepository,
                        ProductService productService, PaymentClient paymentClient,
                        TransactionTemplate transactionTemplate) {
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.paymentClient = paymentClient;
        this.transactionTemplate = transactionTemplate;
    }

    // NOT @Transactional
    public CheckoutResponse checkOut(CheckOut checkOut, Long customerId) {

        // Step 1: short transaction: validate cart, reserve stock, save order as Pending
        OrderDraft draft = transactionTemplate.execute(tx -> createPendingOrder(checkOut, customerId));

        // Step 2: payment call, outside any DB transaction
        PaymentResponse payment = paymentClient.charge(
                String.valueOf(draft.orderId()), draft.totalAmount());

        // Step 3: act on the result
        switch (payment.status()) {
            case SUCCESS -> {
                orderRepository.updateStatus(draft.orderId(), OrderStatus.PAID.getLabel());
                return new CheckoutResponse(draft.orderId(), OrderStatus.PAID,
                        "Order placed successfully");
            }
            case FAILED -> {
                transactionTemplate.executeWithoutResult(tx -> {
                    releaseStock(draft.items());
                    orderRepository.updateStatus(draft.orderId(), OrderStatus.PAYMENT_FAILED.getLabel());
                });
                return new CheckoutResponse(draft.orderId(), OrderStatus.PAYMENT_FAILED,
                        "Payment failed, order not placed");
            }
            default -> { // UNAVAILABLE
                orderRepository.updateStatus(draft.orderId(), OrderStatus.PAYMENT_PENDING.getLabel());
                return new CheckoutResponse(draft.orderId(), OrderStatus.PAYMENT_PENDING,
                        "Payment service unavailable, we'll retry shortly");
            }
        }
    }

    private OrderDraft createPendingOrder(CheckOut checkOut, Long customerId) {
        Long cartId = cartRepository.fetchCart(customerId)
                .orElseThrow(() -> new RuntimeException("Cart details not found"));
        List<CartItem> items = cartRepository.fetchCartItems(cartId);
        if (items.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        BigDecimal total = items.stream()
                .map(i -> productService.getProduct(i.getProductId()).getPrice()
                        .multiply(new BigDecimal(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        updateProductQuantity(items);

        Order order = new Order();
        order.setAddressId(checkOut.getAddressId());
        order.setCustomerId(customerId);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING.getLabel());
        order.setTotalAmount(total);
        long id = orderRepository.save(order);

        return new OrderDraft(id, items, total);
    }

    private void releaseStock(List<CartItem> items) {
        for (CartItem item : items) {
            productService.restoreProductQuantity(item.getProductId(), item.getQuantity());
        }
    }

    public void updateProductQuantity(List<CartItem> cartItemList) {
        for (CartItem cartItem : cartItemList) {
            productService.updateProductQuantity(cartItem.getProductId(), cartItem.getQuantity());
        }
    }

    private record OrderDraft(long orderId, List<CartItem> items, BigDecimal totalAmount) {}
}