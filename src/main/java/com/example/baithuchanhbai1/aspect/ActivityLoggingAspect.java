package com.example.baithuchanhbai1.aspect;

import com.example.baithuchanhbai1.entity.InventoryLog;
import com.example.baithuchanhbai1.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ActivityLoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning("execution(* com.example.baithuchanhbai1.service.ProductService.stock*(..)) && args(sku, quantity, username, role)")
    public void logStockActivity(JoinPoint joinPoint, String sku, int quantity, String username, String role) {
        String actionName = joinPoint.getSignature().getName(); // e.g., stockIn or stockOut
        
        String actionStr = actionName.equals("stockIn") ? "Stock In" : "Stock Out";

        String detail = String.format("[%s] - User: [%s] performed [%s] successfully. Quantity changed: [%d]",
                LocalDateTime.now().toString(), username, actionStr, quantity);

        InventoryLog log = InventoryLog.builder()
                .timestamp(LocalDateTime.now())
                .username(username)
                .action(actionStr)
                .detail(detail)
                .build();

        inventoryLogRepository.save(log);
    }
}
