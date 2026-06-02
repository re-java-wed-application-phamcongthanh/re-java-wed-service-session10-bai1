package com.example.baithuchanhbai1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* com.example.baithuchanhbai1.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkSecurity(JoinPoint joinPoint, Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("User does not have ADMIN privileges to perform this action.");
        }
    }
}
