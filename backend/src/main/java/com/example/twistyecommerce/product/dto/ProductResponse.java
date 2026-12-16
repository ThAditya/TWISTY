package com.example.twistyecommerce.product.dto;

import com.example.twistyecommerce.product.enums.ProductCategory;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponse (
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stockQty,
        String sku,
        boolean isActive,
        ProductCategory productCategory,
        List<String> images
){
}
