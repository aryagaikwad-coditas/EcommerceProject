package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Entity.Order;
import com.example.ecommerceproject.Repository.OrderRepository;
import com.example.ecommerceproject.Repository.ProductRepository;
import com.example.ecommerceproject.Repository.UserRepository;
import com.example.ecommerceproject.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {


    private final OrderService orderService;

    @PostMapping
    public Order placeOrder(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity
    ){
        return orderService.placeOrder(userId,productId,quantity);
    }


    @PutMapping("/cancel")
    public Order cancelOrder(@RequestParam Long userId, @RequestParam Long orderId){
        return orderService.cancelOrder(userId,orderId);
    }
}
