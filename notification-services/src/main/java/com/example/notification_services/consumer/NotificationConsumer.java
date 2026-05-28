package com.example.notification_services.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.example.order_services.OrderEvent;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotificationConsumer {

	@KafkaListener(topics = "order-events", groupId = "${spring.kafka.consumer.group-id}")
	public void consumeOrder(OrderEvent event) {
		log.info("========================================");
		log.info("📱 [NOTIFICATION SERVICE] Processing Order: {}", event.getOrderId());
		
		if (event.getCustomerName() != null && event.getCustomerName().toLowerCase().contains("fail")) {
			log.error("❌ Simulating processing error for customer: {}", event.getCustomerName());
			throw new RuntimeException("Simulated processing error in Notification Service!");
		}
		log.info("📱 Sending SMS to: {}", event.getCustomerName());
		log.info("📱 Message: Your order #{} has been confirmed!", event.getOrderId());
		log.info("📱 Total amount: ${}", event.getAmount());
		log.info("📱 Notification sent successfully!");
		log.info("========================================");
		
		// Simulate SMS sending
		sendSms(event);
	}

	@KafkaListener(topics = "order-events.notification.dlt", groupId = "notification-dlt-group")
	public void consumeDlt(OrderEvent event, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
		log.info("========================================");
		log.warn("🚨 [NOTIFICATION DLT CONSUMER] Received failed order event from DLT topic [{}]: {}", topic, event.getOrderId());
		log.warn("🚨 Failed customer: {}", event.getCustomerName());
		log.info("========================================");
	}

	private void sendSms(OrderEvent event) {
		try {
			Thread.sleep(50);
		} catch (InterruptedException e) {
		}
	}
}
