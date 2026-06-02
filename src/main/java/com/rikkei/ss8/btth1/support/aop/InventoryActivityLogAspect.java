package com.rikkei.ss8.btth1.support.aop;

import com.rikkei.ss8.btth1.entity.InventoryLog;
import com.rikkei.ss8.btth1.repository.InventoryLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class InventoryActivityLogAspect {
    private final InventoryLogRepository inventoryLogRepository;

    @Pointcut("execution(* com.rikkei.ss8.btth1.service.InventoryService.stockIn(..)) && args(sku, quantity, username, role)")
    public void stockInPointcut(String sku, int quantity, String username, String role) {
    }

    @Pointcut("execution(* com.rikkei.ss8.btth1.service.InventoryService.stockOut(..)) && args(sku, quantity, username, role)")
    public void stockOutPointcut(String sku, int quantity, String username, String role) {
    }

    @AfterReturning(value = "stockInPointcut(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockIn(String sku, int quantity, String username, String role) {
        save(username, "STOCK_IN", quantity);
    }

    @AfterReturning(value = "stockOutPointcut(sku, quantity, username, role)", argNames = "sku,quantity,username,role")
    public void logStockOut(String sku, int quantity, String username, String role) {
        save(username, "STOCK_OUT", quantity);
    }

    private void save(String username, String action, int quantityChanged) {
        LocalDateTime now = LocalDateTime.now();
        InventoryLog log = new InventoryLog();
        log.setTimestamp(now);
        log.setUsername(username);
        log.setAction(action);
        log.setDetail("[" + now + "] - User: " + username + " performed " + action
                + " successfully. Quantity changed: " + quantityChanged);
        inventoryLogRepository.save(log);
    }
}

