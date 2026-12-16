package com.example.twistyecommerce.product.service;

import com.example.twistyecommerce.product.enums.ProductCategory;
import com.example.twistyecommerce.product.enums.ProductSort;

import com.example.twistyecommerce.product.model.Product;
import com.example.twistyecommerce.product.store.InMemoryProductStore;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Comparator;
import java.util.Locale;

@Service
public class ProductService {
    private final InMemoryProductStore productStore;

    public ProductService(InMemoryProductStore productStore) {
        this.productStore = productStore;
    }

    public Product createProduct(Product product){
        validateProduct(product);
        normalizedProduct(product);
        checkDuplicateSku(product.getSku(), null);

        product.setId(null);
        if(product.getActive() == null){
            product.setActive(true);
        }

        return productStore.save(product);
    }

    public Product getProductById(Long id){
        return productStore.findById(id).orElseThrow(() -> new NoSuchElementException(
            "Product Not found By Id: " + id
        ));
    }

    public List<Product> getAllProducts(){
        return productStore.findAll();
    }

    public Product updateProduct(Long id, Product updateProduct){
        validateProduct(updateProduct);
        normalizedProduct(updateProduct);

        Product existingProduct = getProductById(id);

        checkDuplicateSku(updateProduct.getSku(), id);

        existingProduct.setName(updateProduct.getName());
        existingProduct.setDescription(updateProduct.getDescription());
        if(updateProduct.getActive() !=null){
            existingProduct.setActive(updateProduct.getActive());
        }
        existingProduct.setSku(updateProduct.getSku());
        existingProduct.setPrice(updateProduct.getPrice());
        existingProduct.setStockQty(updateProduct.getStockQty());
        existingProduct.setImages(updateProduct.getImages());
        existingProduct.setCategory(updateProduct.getCategory());

        return productStore.save(existingProduct);
    }

    public void deleteProduct(Long id){
        boolean deleted = productStore.deleteById(id);

        if(!deleted) {
            throw new NoSuchElementException("No such product by id: " + id);
        }
    }

    private void validateProduct(Product product){
        if(product == null){
            throw new IllegalArgumentException("Product can not be null");
        }
        if (product.getName() == null || product.getName().isBlank()){
            throw new IllegalArgumentException("Name can not be Null");
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Product price must be greater than Zero");
        }
        if(product.getStockQty() == null || product.getStockQty() < 0){
            throw new IllegalArgumentException("Product stock quantity can not be negative or null");
        }
        if (product.getSku() == null || product.getSku().isBlank()) {
            throw new IllegalArgumentException("Product SKU is required");
        }
        if (product.getCategory() == null){
            throw new IllegalArgumentException("Product category is required");
        }
    }

    private void normalizedProduct(Product product){
        product.setName(product.getName().trim());
        product.setSku(product.getSku().trim().toUpperCase());
    }

    private void checkDuplicateSku(String sku, Long excludeProductId){
        boolean duplicateExists = productStore.findAll().stream().anyMatch(product -> product.getSku().equalsIgnoreCase(sku) && !product.getId().equals(excludeProductId));

        if (duplicateExists){
            throw new IllegalArgumentException("Product SKU already exists: "+sku);
        }
    }

    public List<Product> searchProducts(
            String q,
            ProductCategory category,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Boolean active,
            ProductSort sort
    ){
        if (minPrice != null && minPrice.signum() < 0){
            throw new IllegalArgumentException("Minimum price cannot be negative");
        }

        if (maxPrice != null && maxPrice.signum() < 0){
            throw new IllegalArgumentException("Minimum price cannot be negative");
        }

        if (minPrice != null && maxPrice != null && minPrice.compareTo(maxPrice) > 0){
            throw new IllegalArgumentException("Minimum price cannot exceed maximum price");
        }

        String keyword = q == null ? "" : q.trim().toLowerCase(Locale.ROOT);

        return productStore.findAll()
                .stream()
                .filter(product -> keyword.isEmpty() || matchesKeyword(product, keyword))
                .filter(product -> category == null || product.getCategory()==category)
                .filter(product -> maxPrice == null || product.getPrice().compareTo(maxPrice) <= 0)
                .filter(product -> active == null || active.equals(product.getActive()))
                .sorted(getProductComparator(sort)).toList();

    }

    private boolean matchesKeyword(Product product, String keyword){
        return containsKeyword(product.getName(), keyword) || containsKeyword(product.getDescription(), keyword)
                        || containsKeyword(product.getSku(), keyword);
    }

    private boolean containsKeyword(String value, String keyword){
        return value != null && value.toLowerCase(Locale.ROOT).contains(keyword);
    }

    private Comparator<Product> getProductComparator(ProductSort sort) {

        if (sort == null) {
            sort = ProductSort.NEWEST;
        }

        return switch (sort) {

            case PRICE_ASC ->
                    Comparator.comparing(Product::getPrice);

            case PRICE_DESC ->
                    Comparator.comparing(Product::getPrice)
                            .reversed();

            case NAME_ASC ->
                    Comparator.comparing(
                            Product::getName,
                            String.CASE_INSENSITIVE_ORDER
                    );

            case NAME_DESC ->
                    Comparator.comparing(
                            Product::getName,
                            String.CASE_INSENSITIVE_ORDER
                    ).reversed();

            case NEWEST ->
                    Comparator.comparing(Product::getId)
                            .reversed();

            case OLDEST ->
                    Comparator.comparing(Product::getId);
        };
    }


}
