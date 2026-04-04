package com.microservices.order_service.dto;

import lombok.Data;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Data
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private String role;

}
