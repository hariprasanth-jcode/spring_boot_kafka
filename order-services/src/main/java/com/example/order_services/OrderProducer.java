package com.example.order_services;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderProducer {

	
	 private final KafkaTemplate<String, OrderEvent> kafkaTemplate;
	    private static final String TOPIC = "order-events";
	    private int counter = 0;
	    
	    public void sendOrder(OrderEvent event) {
	        // Round-robin across 2 partitions for load balancing
	        int partition = counter % 2;
	        String key = String.valueOf(partition);
	        
	        kafkaTemplate.send(TOPIC, key, event);
	        log.info("📦 Order sent to partition {}: OrderId={}, Customer={}", 
	                 partition, event.getOrderId(), event.getCustomerName());
	        counter++;
	    }
}
