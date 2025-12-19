package com.example.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class OrderConsumer {

    private static final Logger logger = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(topics = "orders", groupId = "order-group")
    public void consumeOrder(OrderDto order) {
        logger.info("Received order: {}", order.getOrderId());
        logger.info("Product: {}, Quantity: {}, Price: ${}",
                order.getProductName(),
                order.getQuantity(),
                order.getPrice());
        logger.info("Sending confirmation email to: {}", order.getCustomerEmail());
    }
}

