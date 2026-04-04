package com.microservices.order_service.kafka;

import com.microservices.order_service.dto.OrderPlacedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Component
@RequiredArgsConstructor
@Slf4j

//Producer class to publish order placed events to Kafka topic
public class OrderEventProducer {

    // Kafka topic name where the order placed events will be published
    private static final String TOPIC = "order-placed";

    // KafkaTemplate to send messages to the Kafka topic via constructor injection
    private final KafkaTemplate<String, OrderPlacedEvent> kafkaTemplate;

    // publish the order placed event to the Kafka topic
    public void publishOrderPlacedEvent(OrderPlacedEvent orderPlacedEvent) {
        log.info("Publishing order placed event for orderId: {}", orderPlacedEvent.getOrderId());
        kafkaTemplate.send(TOPIC, String.valueOf(orderPlacedEvent.getOrderId()), orderPlacedEvent);
        log.info("Order placed event published successfully for orderId: {}", orderPlacedEvent.getOrderId());

    }

}
