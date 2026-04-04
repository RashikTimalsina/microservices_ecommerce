package com.microservices.order_service.repository;

import com.microservices.order_service.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */
public interface OrderRepository extends JpaRepository<Order,Long> {

    List<Order> findByUserId(Long userId);

}
