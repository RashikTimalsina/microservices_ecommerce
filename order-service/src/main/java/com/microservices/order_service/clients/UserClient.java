package com.microservices.order_service.clients;

import com.microservices.order_service.dto.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@FeignClient(name = "user-service", url = "${services.user-service-url}")
public interface UserClient {

    @GetMapping("api/users/{id}")
    UserResponse getUserById(@PathVariable Long id);

}
