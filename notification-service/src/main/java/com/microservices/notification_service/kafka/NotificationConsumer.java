package com.microservices.notification_service.kafka;

import com.microservices.notification_service.dto.OrderPlacedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * @author RashikTimalsina
 * @created 05/04/2026
 */

//Kafka Consumer Class
@Component
@Slf4j
public class NotificationConsumer {

    // Listen to the "order-placed" topic and process incoming order events
    @KafkaListener(topics = "order-placed", groupId = "notification-service-group")
    public void handleOrderPlaced(OrderPlacedEvent event){

        log.info("========NEW ORDER NOTIFICATION========");
        log.info("║ Order ID    : {}", event.getOrderId());
        log.info("║ Customer    : {}", event.getUserEmail());
        log.info("║ Product     : {}", event.getProductName());
        log.info("║ Quantity    : {}", event.getQuantity());
        log.info("║ Status      : {}", event.getStatus());
        log.info("========================================");
        log.info("Email sent to: {}",event.getUserEmail());

    }

}
