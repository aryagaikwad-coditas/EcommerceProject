package com.example.ecommerceproject.Controller;

import com.example.ecommerceproject.Entity.Product;
import com.example.ecommerceproject.Repository.ProductRepository;
import com.example.ecommerceproject.Service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PutMapping
    public Product updateProduct(@RequestParam Long userId, @RequestParam Long productId, @RequestParam double price , @RequestParam int stock) {
        return productService.updateProduct(userId,productId,price,stock);
    }


}
