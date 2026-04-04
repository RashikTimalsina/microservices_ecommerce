package com.microservices.order_service.clients;

import com.microservices.order_service.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@FeignClient(name = "product-service", url = "${services.product-service-url}")
public interface ProductClient {

    @GetMapping("/api/products/{id}")
    ProductResponse getProductById(@PathVariable Long id);

    @PatchMapping("/api/products/{id}/stock")
    ProductResponse updateStock(@PathVariable Long id,
                                @RequestParam Integer quantity);

}
