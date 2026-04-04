package com.microservices.order_service.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Data
@Builder
public class OrderResponse {

    private Long id;

    private Long userId;

    private String userName;

    private Long productId;

    private String productName;

    private Integer quantity;

    private BigDecimal totalPrice;

    private String status;

    private LocalDateTime createdAt;

}
