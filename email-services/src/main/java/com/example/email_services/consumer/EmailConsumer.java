package com.example.email_services.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.example.order_services.OrderEvent;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class EmailConsumer {

	@KafkaListener(topics = "order-events", groupId = "${spring.kafka.consumer.group-id}")
	public void consumeOrder(OrderEvent event) {
		log.info("========================================");
		log.info("📧 [EMAIL SERVICE] Processing Order: {}", event.getOrderId());
		
		if (event.getCustomerName() != null && event.getCustomerName().toLowerCase().contains("fail")) {
			log.error("❌ Simulating processing error for customer: {}", event.getCustomerName());
			throw new RuntimeException("Simulated processing error in Email Service!");
		}
		log.info("📧 Sending email to: {}", event.getCustomerEmail());
		log.info("📧 Subject: Order Confirmation #{}", event.getOrderId());
		log.info("📧 Dear {},", event.getCustomerName());
		log.info("📧 Thank you for your order!");
		log.info("📧 Product: {} x {}", event.getProductName(), event.getQuantity());
		log.info("📧 Total Amount: ${}", event.getAmount());
		log.info("📧 Email sent successfully!");
		log.info("========================================");
		sendEmail(event);
	}

	@KafkaListener(topics = "order-events.email.dlt", groupId = "email-dlt-group")
	public void consumeDlt(OrderEvent event, @Header(KafkaHeaders.RECEIVED_TOPIC) String topic) {
		log.info("========================================");
		log.warn("🚨 [EMAIL DLT CONSUMER] Received failed order event from DLT topic [{}]: {}", topic, event.getOrderId());
		log.warn("🚨 Failed customer: {}", event.getCustomerName());
		log.warn("🚨 Failed email: {}", event.getCustomerEmail());
		log.info("========================================");
	}
	
	private void sendEmail(OrderEvent event) {
		try { Thread.sleep(50); } catch (InterruptedException e) {}
	}
}
