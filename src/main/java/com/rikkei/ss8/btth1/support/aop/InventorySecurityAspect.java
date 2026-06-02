package com.rikkei.ss8.btth1.support.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class InventorySecurityAspect {
    @Before(value = "execution(* com.rikkei.ss8.btth1.service.InventoryService.deleteProduct(..)) && args(id, username, role)",
            argNames = "id,username,role")
    public void checkAdmin(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Chỉ ADMIN mới được phép xóa sản phẩm.");
        }
    }
}

