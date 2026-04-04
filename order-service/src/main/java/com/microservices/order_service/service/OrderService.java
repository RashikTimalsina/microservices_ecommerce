package com.microservices.order_service.service;

import com.microservices.order_service.clients.ProductClient;
import com.microservices.order_service.clients.UserClient;
import com.microservices.order_service.dto.*;
import com.microservices.order_service.entity.Order;
import com.microservices.order_service.kafka.OrderEventProducer;
import com.microservices.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author RashikTimalsina
 * @created 01/04/2026
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final OrderEventProducer orderEventProducer;

    public OrderResponse placeOrder(CreateOrderRequest request) {

        // Verify user exists
        log.info("Verifying user with id: {}", request.getUserId());
        UserResponse user = userClient.getUserById(request.getUserId());

        //  Verify product exists and has enough stock
        log.info("Verifying product with id: {}", request.getProductId());
        ProductResponse product = productClient.getProductById(request.getProductId());

        if (product.getStock() < request.getQuantity()) {
            throw new RuntimeException(
                    "Insufficient stock. Available: " + product.getStock()
                            + ", Requested: " + request.getQuantity()
            );
        }

        // Calculate total price
        java.math.BigDecimal totalPrice = product.getPrice()
                .multiply(java.math.BigDecimal.valueOf(request.getQuantity()));

        //  Save the order
        Order order = Order.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .totalPrice(totalPrice)
                .status(Order.OrderStatus.CONFIRMED)
                .build();

        Order saved = orderRepository.save(order);
        log.info("Order saved with id: {}", saved.getId());

        // Reduce product stock
        Integer newStock = product.getStock() - request.getQuantity();
        productClient.updateStock(request.getProductId(), newStock);
        log.info("Stock updated for product: {}", request.getProductId());

        //  Publish Kafka event
        OrderPlacedEvent event = OrderPlacedEvent.builder()
                .orderId(saved.getId())
                .userId(user.getId())
                .userEmail(user.getEmail())
                .productName(product.getName())
                .quantity(request.getQuantity())
                .status(saved.getStatus().name())
                .build();

        orderEventProducer.publishOrderPlacedEvent(event);

        return mapToResponse(saved, user, product);


    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    UserResponse user = userClient.getUserById(order.getUserId());
                    ProductResponse product = productClient.getProductById(order.getProductId());
                    return mapToResponse(order, user, product);
                })
                .collect(Collectors.toList());
    }

    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
        UserResponse user = userClient.getUserById(order.getUserId());
        ProductResponse product = productClient.getProductById(order.getProductId());
        return mapToResponse(order, user, product);
    }

    public List<OrderResponse> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(order -> {
                    UserResponse user = userClient.getUserById(order.getUserId());
                    ProductResponse product = productClient.getProductById(order.getProductId());
                    return mapToResponse(order, user, product);
                })
                .collect(Collectors.toList());
    }

    private OrderResponse mapToResponse(Order order,
                                        UserResponse user,
                                        ProductResponse product) {
        return OrderResponse.builder()
                .id(order.getId())
                .userId(order.getUserId())
                .userName(user.getName())
                .productId(order.getProductId())
                .productName(product.getName())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus().name())
                .createdAt(order.getCreatedAt())
                .build();
    }

}
