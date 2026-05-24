package org.example.ex_05.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.example.ex_05.dto.PlaceOrderRequest;
import org.example.ex_05.dto.PlaceOrderResponse;
import org.example.ex_05.service.PlaceOrderService;
import org.example.ex_05.util.StockCodeNormalizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<PlaceOrderResponse> placeOrder(
            @Valid @RequestBody PlaceOrderRequest request,
            @RequestHeader("X-User") String username,
            HttpServletRequest httpRequest) {

        // Normalize input (convert to uppercase)
        StockCodeNormalizer.normalize(request);

        // Pass through aspect chain and execute placeOrder
        PlaceOrderResponse response = placeOrderService.placeOrder(request, username);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}


