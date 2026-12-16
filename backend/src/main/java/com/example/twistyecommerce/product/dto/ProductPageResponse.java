package com.example.twistyecommerce.product.dto;

import java.util.List;

public record ProductPageResponse (
        List<ProductResponse> content,
        int page,
        int size,
        long totalElement,
        int totalPages,
        boolean first,
        boolean last
){}