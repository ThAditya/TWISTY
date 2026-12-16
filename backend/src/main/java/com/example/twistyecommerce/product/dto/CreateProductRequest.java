package com.example.twistyecommerce.product.dto;

import com.example.twistyecommerce.product.enums.ProductCategory;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.List;

public record CreateProductRequest (
        @NotBlank(message = "Product name is required")
        @Size(max = 150)
        String name,
        @Size(max = 2000)
        String description,

        @NotNull(message = "Product price is required")
        @DecimalMin(value = "0.0", inclusive = false)
        BigDecimal price,

        @NotNull(message = "Stock quantity is required")
        @PositiveOrZero
        Integer stockQty,

        @NotBlank(message = "Product SKU is required")
        @Size(max = 60)
        String sku,

        @NotNull(message = "Product category is required")
        ProductCategory category,

        List<String> images

        ){}
