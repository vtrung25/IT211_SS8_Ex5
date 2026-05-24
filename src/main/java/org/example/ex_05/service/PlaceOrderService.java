package org.example.ex_05.service;

import org.example.ex_05.dto.PlaceOrderRequest;
import org.example.ex_05.dto.PlaceOrderResponse;
import org.example.ex_05.entity.StockOrder;
import org.example.ex_05.exception.MarginViolationException;
import org.example.ex_05.repository.StockOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlaceOrderService {

    @Autowired
    private StockOrderRepository stockOrderRepository;

    // Reference price for margin violation check
    private static final Double REFERENCE_PRICE = 100.0;
    private static final Double MARGIN_THRESHOLD = 0.07; // 7%

    public PlaceOrderResponse placeOrder(PlaceOrderRequest request, String username) {
        // Check margin violation
        Double marginDeviation = Math.abs(request.getPrice() - REFERENCE_PRICE) / REFERENCE_PRICE;
        if (marginDeviation > MARGIN_THRESHOLD) {
            throw new MarginViolationException(
                String.format("Price deviation %.2f%% exceeds maximum allowed margin of %.2f%%",
                    marginDeviation * 100, MARGIN_THRESHOLD * 100)
            );
        }

        // Create and save the stock order
        StockOrder order = new StockOrder();
        order.setStockCode(request.getStockCode());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderType(request.getOrderType());
        order.setUsername(username);
        order.setCreatedAt(System.currentTimeMillis());

        StockOrder savedOrder = stockOrderRepository.save(order);

        return PlaceOrderResponse.builder()
            .orderId(savedOrder.getId())
            .stockCode(savedOrder.getStockCode())
            .quantity(savedOrder.getQuantity())
            .price(savedOrder.getPrice())
            .orderType(savedOrder.getOrderType())
            .status("SUCCESS")
            .message("Order placed successfully")
            .build();
    }
}

