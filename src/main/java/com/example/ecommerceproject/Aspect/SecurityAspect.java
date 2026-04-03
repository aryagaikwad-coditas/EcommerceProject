package com.example.ecommerceproject.Aspect;

import com.example.ecommerceproject.Entity.User;
import com.example.ecommerceproject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;


@Aspect
@Component
@RequiredArgsConstructor
public class SecurityAspect {

    private final UserRepository userRepository;

    @Before("execution(* com.project.ecommerce.service.ProductService.updateProduct(..))")
    public void checkAdmin(JoinPoint joinPoint) {

        Object[] args = joinPoint.getArgs();
        Long userId = (Long) args[0];

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new RuntimeException("Access Denied: Admin only");
        }

        System.out.println("SECURITY CHECK PASSED (ADMIN)");
    }
}