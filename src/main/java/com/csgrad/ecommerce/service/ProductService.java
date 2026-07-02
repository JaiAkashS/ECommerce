package com.csgrad.ecommerce.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.csgrad.ecommerce.domain.Product;
import com.csgrad.ecommerce.repository.ProductRepository;
import com.csgrad.ecommerce.dto.ProductResponse;
import com.csgrad.ecommerce.exception.ProductNotFoundException;
import com.csgrad.ecommerce.dto.ProductRequest;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductResponse> responses = new ArrayList<>();
        for (Product p : products) {
            responses.add(new ProductResponse(p.getId(), p.getName(), p.getDescription(), p.getStockQuantity(),
                    p.getPrice(), p.getCreatedAt()));
        }
        return responses;
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product p = new Product(null, request.getName(), request.getDescription(), request.getStockQuantity(),
                request.getPrice());
        Product saved = productRepository.save(p);
        return new ProductResponse(saved.getId(), saved.getName(), saved.getDescription(), saved.getStockQuantity(),
                saved.getPrice(), saved.getCreatedAt());

    }

    public ProductResponse findProductById(Long id) {
        Optional<Product> p = productRepository.findById(id);
        Product res = p.orElseThrow(() -> new ProductNotFoundException(id));
        return new ProductResponse(id, res.getName(), res.getDescription(), res.getStockQuantity(), res.getPrice(),
                res.getCreatedAt());
    }
}
