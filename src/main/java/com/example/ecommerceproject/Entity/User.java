package com.example.ecommerceproject.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 100, nullable = false)
    private String email;

    private String role; // role is admin or customer

    @OneToMany(cascade = CascadeType.ALL)
    private List<Order> orders;


}
