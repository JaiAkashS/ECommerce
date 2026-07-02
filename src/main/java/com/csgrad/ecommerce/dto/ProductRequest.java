package com.csgrad.ecommerce.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductRequest {
    @NotBlank(message = "Name should not be empty")
    private String name;
    private String description;
    @NotNull(message = "Stock quantity is requied")
    @PositiveOrZero(message = "Stock should be zero or more")
    private Integer stockQuantity;

    @NotNull(message = "Price is required")
    @Positive(message = "Price should be greater than 0")
    private BigDecimal price;

    public ProductRequest() {
    }

    public ProductRequest(String name, String description, Integer stockQuantity, BigDecimal price) {
        this.name = name;
        this.description = description;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}