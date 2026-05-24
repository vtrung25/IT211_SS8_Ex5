package org.example.ex_05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("execution(* org.example.ex_05.service.PlaceOrderService.placeOrder(..))")
    public void logOrderRequest(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("\n========== ORDER REQUEST LOG ==========\n");
        logMessage.append("Method: ").append(joinPoint.getSignature().getName()).append("\n");
        
        if (args.length > 0) {
            logMessage.append("Request Details:\n");
            logMessage.append("  - Stock Code: ").append(args[0]).append("\n");
            logMessage.append("  - Arguments: ").append(java.util.Arrays.toString(args)).append("\n");
        }
        
        logMessage.append("Timestamp: ").append(System.currentTimeMillis()).append("\n");
        logMessage.append("=====================================\n");
        
        System.out.println(logMessage.toString());
    }
}

