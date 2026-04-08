package com.example.ecommerceproject.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    private double totalPrice;

    private String status;

    private LocalDateTime createdAt;

    // ONE USER CAN HAVE MULTIPLE ORDER
    @ManyToOne
    @JoinColumn
    private User user;

    // multiple order have same product
    @ManyToOne
    @JoinColumn
    private Product product;

}
