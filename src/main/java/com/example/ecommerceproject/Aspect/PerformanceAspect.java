package com.example.ecommerceproject.Aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* com.project.ecommerce.service..(..))")
    public Object trackTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("PERFORMANCE LOG");
        System.out.println("Method: " + joinPoint.getSignature());
        System.out.println("Time Taken: " + (end - start) + " ms");

        return result;
    }
}
