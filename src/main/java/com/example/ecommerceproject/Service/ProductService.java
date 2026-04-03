package com.example.ecommerceproject.Service;

import com.example.ecommerceproject.Entity.Product;
import com.example.ecommerceproject.Entity.User;
import com.example.ecommerceproject.Repository.ProductRepository;
import com.example.ecommerceproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    private final UserRepository userRepository;

    public Product updateProduct(Long userId , Long productId , double price , int stock) {
        Product product = productRepository.findById(productId).orElseThrow(()-> new RuntimeException("product not found"));

        User user = userRepository.findById(userId).orElseThrow(()-> new RuntimeException("user not found"));

        product.setPrice(price);
        product.setStock(stock);

        return productRepository.save(product);

    }
}
