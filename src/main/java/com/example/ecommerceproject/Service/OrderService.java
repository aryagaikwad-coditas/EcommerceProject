package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Entity.Order;
import com.example.ecommerceproject.Entity.Product;
import com.example.ecommerceproject.Entity.User;
import com.example.ecommerceproject.Repository.OrderRepository;
import com.example.ecommerceproject.Repository.ProductRepository;
import com.example.ecommerceproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    public Order placeOrder(Long userId, Long productId, Integer quantity) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("user not found"));

        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("product not found"));

        if(product.getStock() < quantity) {
            throw new RuntimeException("product not enough stock");
        }
         product.setStock(product.getStock() - quantity);
        Order order = Order.builder().user(user).product(product).quantity(quantity).totalPrice(product.getPrice()).status("CREATED").createdAt(LocalDateTime.now()).build();

        return orderRepository.save(order);
    }


    public Order cancelOrder(Long userId, Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("order not found"));
        if(! order.getUser().getId().equals(userId)) {
            throw new RuntimeException("user not owned");
        }
        order.setStatus("CANCELLED");
        return orderRepository.save(order);
    }
}
