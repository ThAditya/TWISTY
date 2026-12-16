package com.example.twistyecommerce.product.mapper;

import com.example.twistyecommerce.product.dto.CreateProductRequest;
import com.example.twistyecommerce.product.dto.ProductResponse;
import com.example.twistyecommerce.product.model.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class ProductMapper {
    public Product toProduct(CreateProductRequest request){
        Product product = new Product();

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setSku(request.sku());
        product.setStockQty(request.stockQty());
        product.setCategory(request.category());
        product.setImages(request.images() == null ? new ArrayList<>() : request.images());
        return product;
    }

    public ProductResponse toResponse(Product product){
        return new ProductResponse (
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStockQty(),
                product.getSku(),
                product.getActive(),
                product.getCategory(),
                product.getImages()
        );
    }
}
