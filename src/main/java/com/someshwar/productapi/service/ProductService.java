package com.someshwar.productapi.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.someshwar.productapi.dto.ProductRequest;
import com.someshwar.productapi.dto.ProductResponse;
import com.someshwar.productapi.entity.Product;
import com.someshwar.productapi.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public Page<ProductResponse> getAll(Pageable pageable) {
        return repository.findAll(pageable)
                .map(this::mapToResponse);
    }

    public ProductResponse getById(Integer id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToResponse(product);
    }

    public ProductResponse create(ProductRequest request) {
        Product product = new Product();
        product.setProductName(request.getProductName());
        product.setCreatedBy("admin");
        product.setCreatedOn(LocalDateTime.now());

        return mapToResponse(repository.save(product));
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    private ProductResponse mapToResponse(Product p) {
        return ProductResponse.builder()
                .id(p.getId())
                .productName(p.getProductName())
                .createdBy(p.getCreatedBy())
                .createdOn(p.getCreatedOn())
                .build();
    }
}

