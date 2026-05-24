package org.example.ex_05.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.ex_05.validation.ValidLotSize;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderRequest {
    
    @NotBlank(message = "Stock code is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "Stock code must be exactly 3 uppercase letters")
    private String stockCode;
    
    @NotNull(message = "Quantity is required")
    @ValidLotSize
    private Integer quantity;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private Double price;
    
    @NotBlank(message = "Order type is required")
    @Pattern(regexp = "^(BUY|SELL)$", message = "Order type must be either BUY or SELL")
    private String orderType;
}


