package com.microservices.notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author RashikTimalsina
 * @created 05/04/2026
 */

// DTO class representing the order placed event received from Kafka
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPlacedEvent {

    private Long orderId;

    private Long userId;

    private String userEmail;

    private String productName;

    private Integer quantity;

    private String status;

}
