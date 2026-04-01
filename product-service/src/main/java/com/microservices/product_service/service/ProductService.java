package com.microservices.product_service.service;

import com.microservices.product_service.dto.CreateProductRequest;
import com.microservices.product_service.dto.ProductResponse;
import com.microservices.product_service.entity.Product;
import com.microservices.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author RashikTimalsina
 * @created 31/03/2026
 */

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(CreateProductRequest request) {
        Product.Category category;
        try {
            category = Product.Category.valueOf(
                    request.getCategory().toUpperCase()
            );
        } catch (IllegalArgumentException | NullPointerException e) {
            category = Product.Category.OTHER;
        }

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();

        return mapToResponse(productRepository.save(product));
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with id: " + id
                ));
        return mapToResponse(product);
    }

    public List<ProductResponse> getProductsByCategory(String category) {
        Product.Category cat = Product.Category.valueOf(
                category.toUpperCase()
        );
        return productRepository.findByCategory(cat)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse updateStock(Long id, Integer newStock) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Product not found with id: " + id
                ));
        product.setStock(newStock);
        return mapToResponse(productRepository.save(product));
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .category(product.getCategory().name())
                .createdAt(product.getCreatedAt())
                .build();
    }
}
