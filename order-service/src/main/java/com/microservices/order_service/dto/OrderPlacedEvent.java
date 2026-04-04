package com.microservices.order_service.dto;

import lombok.*;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
//event class to represent the order placed event that will be published to Kafka
public class OrderPlacedEvent {

    private Long orderId;

    private Long userId;

    private String userEmail;

    private String productName;

    private Integer quantity;

    private String status;

}
