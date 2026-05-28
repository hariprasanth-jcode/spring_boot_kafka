package com.example.order_services;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/order")
public class OrderController {

	private final OrderProducer orderProducer;
	
	@PostMapping
    public ResponseEntity<Map<String, String>> createOrder(@RequestBody OrderEvent order) {
        OrderEvent event = OrderEvent.create(
            order.getCustomerId(),
            order.getCustomerName(),
            order.getCustomerEmail(),
            order.getProductName(),
            order.getQuantity() != null ? order.getQuantity() : 1,
            order.getAmount()
        );
        
        orderProducer.sendOrder(event);
        
        log.info("Request Send to Order Controller: orderId={}, customerName={}", 
                event.getOrderId(), event.getCustomerName());
        
        return ResponseEntity.ok(Map.of(
            "status", "success",
            "message", "Order created successfully",
            "orderId", event.getOrderId()
        ));
    }
	
	@GetMapping
	public String a() {
		return "Hi";
	}
	
	 @PostMapping("/batch")
	    public ResponseEntity<String> createBatchOrders() {
	        for (int i = 1; i <= 10; i++) {
	            OrderEvent event = OrderEvent.create(
	                "CUST00" + i,
	                "Customer " + i,
	                "customer" + i + "@example.com",
	                "Product " + i,
	                1,
	                100.0 * i
	            );
	            orderProducer.sendOrder(event);
	            try { Thread.sleep(100); } catch (Exception e) {}
	        }
	        return ResponseEntity.ok("10 orders sent to Kafka");
	    }
}
