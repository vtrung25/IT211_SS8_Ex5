package org.example.ex_05.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stock_orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 3)
    @Pattern(regexp = "^[A-Z]{3}$", message = "Stock code must be exactly 3 uppercase letters")
    private String stockCode;

    @Column(nullable = false)
    @Min(value = 100, message = "Quantity must be at least 100")
    @Pattern(regexp = "^(100|[1-9]\\d{2}|[1-9]\\d{3,})$", message = "Quantity must be a multiple of 100")
    private Integer quantity;

    @Column(nullable = false)
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private Double price;

    @Column(nullable = false)
    @Pattern(regexp = "^(BUY|SELL)$", message = "Order type must be either BUY or SELL")
    private String orderType;

    @Column(name = "username", nullable = false)
    private String username;

    @Column(name = "created_at")
    private Long createdAt;
}

