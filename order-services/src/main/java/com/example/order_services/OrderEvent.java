package com.example.order_services;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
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
	
	public static OrderEvent create(String customerId, String customerName, String customerEmail, String productName,
			Integer quantity, Double amount) {
		OrderEvent event = new OrderEvent();
		event.setOrderId(UUID.randomUUID().toString());
		event.setCustomerId(customerId);
		event.setCustomerName(customerName);
		event.setCustomerEmail(customerEmail);
		event.setProductName(productName);
		event.setQuantity(quantity);
		event.setAmount(amount);
		event.setStatus("CREATED");
		event.setTimestamp(LocalDateTime.now());
		return event;
	}

}
