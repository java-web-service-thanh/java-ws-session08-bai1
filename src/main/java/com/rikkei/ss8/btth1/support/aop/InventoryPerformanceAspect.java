package com.rikkei.ss8.btth1.support.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class InventoryPerformanceAspect {
    @Around("execution(* com.rikkei.ss8.btth1.service.InventoryService.inspectInventory(..))")
    public Object trackInspectInventory(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            return joinPoint.proceed();
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("[PERF] inspectInventory executed in " + (end - start) + " ms");
        }
    }
}

