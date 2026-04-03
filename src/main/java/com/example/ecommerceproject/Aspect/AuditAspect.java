package com.example.ecommerceproject.Aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Aspect
@Component
public class AuditAspect {

    @AfterReturning("execution(* com.project.ecommerce.service.*.*(..))")
    public void logAudit(JoinPoint joinPoint) {

        System.out.println("AUDIT LOG");
        System.out.println("Method: " + joinPoint.getSignature());
        System.out.println("Arguments: " + Arrays.toString(joinPoint.getArgs()));
        System.out.println("Timestamp: " + LocalDateTime.now());
    }
}


