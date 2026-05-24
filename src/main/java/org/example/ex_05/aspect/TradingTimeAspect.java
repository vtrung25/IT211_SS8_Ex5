package org.example.ex_05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.ex_05.exception.MarketClosedException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {
    
    private static final int MARKET_OPEN_HOUR = 9;
    private static final int MARKET_CLOSE_HOUR = 15;

    @Before("execution(* org.example.ex_05.service.PlaceOrderService.placeOrder(..))")
    public void validateTradingTime(JoinPoint joinPoint) {
        LocalTime now = LocalTime.now();
        int currentHour = now.getHour();
        
        if (currentHour < MARKET_OPEN_HOUR || currentHour >= MARKET_CLOSE_HOUR) {
            throw new MarketClosedException(
                String.format("Market is closed. Trading hours are %02d:00 to %02d:00", 
                    MARKET_OPEN_HOUR, MARKET_CLOSE_HOUR)
            );
        }
    }
}

