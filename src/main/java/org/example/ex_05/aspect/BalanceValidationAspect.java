package org.example.ex_05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.example.ex_05.dto.PlaceOrderRequest;
import org.example.ex_05.entity.AccountBalance;
import org.example.ex_05.exception.InsufficientFundsException;
import org.example.ex_05.repository.AccountBalanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    @Autowired
    private AccountBalanceRepository accountBalanceRepository;

    @Before("execution(* org.example.ex_05.service.PlaceOrderService.placeOrder(..))")
    public void validateAccountBalance(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();

        if (args.length < 2) {
            throw new InsufficientFundsException("Invalid arguments");
        }

        PlaceOrderRequest request = (PlaceOrderRequest) args[0];
        String username = (String) args[1];

        // Calculate required amount
        Double requiredAmount = request.getQuantity() * request.getPrice();

        // Query database for account balance
        AccountBalance accountBalance = accountBalanceRepository.findByUsername(username)
            .orElseThrow(() -> new InsufficientFundsException(
                String.format("Account not found for user: %s", username)
            ));

        // Validate balance
        if (accountBalance.getCashAvailable() < requiredAmount) {
            throw new InsufficientFundsException(
                String.format("Insufficient funds. Required: %.2f, Available: %.2f",
                    requiredAmount, accountBalance.getCashAvailable())
            );
        }
    }
}

