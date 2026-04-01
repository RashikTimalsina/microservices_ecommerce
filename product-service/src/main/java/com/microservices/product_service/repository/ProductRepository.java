package com.microservices.product_service.repository;

import com.microservices.product_service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author RashikTimalsina
 * @created 31/03/2026
 */
public interface ProductRepository extends JpaRepository<Product,Long> {
    List<Product> findByCategory(Product.Category category);
    List<Product> findByStockGreaterThan(Integer stock);
}
