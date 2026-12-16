package com.example.twistyecommerce.product.controller;

import com.example.twistyecommerce.product.dto.CreateProductRequest;
import com.example.twistyecommerce.product.dto.ProductResponse;
import com.example.twistyecommerce.product.mapper.ProductMapper;
import com.example.twistyecommerce.product.model.Product;
import com.example.twistyecommerce.product.service.ProductService;
import com.example.twistyecommerce.product.dto.ProductPageResponse;
import com.example.twistyecommerce.product.enums.ProductCategory;
import com.example.twistyecommerce.product.enums.ProductSort;

import java.math.BigDecimal;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    public ProductController(
            ProductService productService,
            ProductMapper productMapper) {

        this.productService = productService;
        this.productMapper = productMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody CreateProductRequest request) {

        Product product = productMapper.toProduct(request);

        return productMapper.toResponse(
                productService.createProduct(product)
        );
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {

        return productService.getAllProducts()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable Long id) {

        return productMapper.toResponse(
                productService.getProductById(id)
        );
    }

    @PutMapping("/{id}")
    public ProductResponse updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody CreateProductRequest request) {

        Product product = productMapper.toProduct(request);

        return productMapper.toResponse(
                productService.updateProduct(id, product)
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);
    }
    @GetMapping("/search")
    public ProductPageResponse searchProducts(
            @RequestParam(required = false)
            String q,

            @RequestParam(required = false)
            ProductCategory category,

            @RequestParam(required = false)
            BigDecimal minPrice,

            @RequestParam(required = false)
            BigDecimal maxPrice,

            @RequestParam(defaultValue = "true")
            Boolean active,

            @RequestParam(defaultValue = "NEWEST")
            ProductSort sort,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "10")
            int size
    ){
        if (size < 1 || size > 100){
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        List<Product> products = productService.searchProducts(
                q,
                category,
                minPrice,
                maxPrice,
                active,
                sort
        );

        int totalElements = products.size();

        int totalPages = (int)Math.ceil((double) totalElements/size);

        int start = (int)Math.min((long) page*size, totalElements);

        int end = (int)Math.min((long) start + size, totalElements);

        List<ProductResponse> content = products.subList(start, end).stream().map(productMapper::toResponse).toList();

        return new ProductPageResponse(
                content,
                page,
                size,
                totalElements,
                totalPages,
                page == 0,
                page >= totalPages - 1
        );
    }

}