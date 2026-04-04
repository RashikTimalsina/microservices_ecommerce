package com.microservices.order_service.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Data
public class ProductResponse {

    private Long id;

    private String name;

    private BigDecimal price;

    private Integer stock;

    private String category;
}
