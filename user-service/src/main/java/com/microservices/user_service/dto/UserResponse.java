package com.microservices.user_service.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author RashikTimalsina
 * @created 31/03/2026
 */

@Data
@Builder
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String role;
    private LocalDateTime createdAt;

}
