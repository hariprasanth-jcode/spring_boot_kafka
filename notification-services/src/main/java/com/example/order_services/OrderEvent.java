package com.example.order_services;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEvent {
    private String orderId;
    private String customerId;
    private String customerName;
    private String customerEmail;
    private String productName;
    private Integer quantity;
    private Double amount;
    private String status;
    private LocalDateTime timestamp;
}
