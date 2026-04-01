package com.microservices.product_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author RashikTimalsina
 * @created 31/03/2026
 */

@Data
public class CreateProductRequest {

    @NotBlank(message="Product name is required")
    private String name;

    private String description;

    @NotNull(message="Price is required")
    @Positive(message="Price must be positive")
    private BigDecimal price;

    @NotNull(message="Stock is required")
    private Integer stock;

    private String category;

}
