package com.example.twistyecommerce.product.model;
import com.example.twistyecommerce.product.enums.ProductCategory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Product {
    private Long id;
    private String name;
    private String Description;
    private BigDecimal price;
    private Integer stockQty;
    private String sku;
    private Boolean active;
    private List<String> images;


    public Product() {
        this.images = new ArrayList<String>();
    }

    private ProductCategory category;

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    public Product(Long id, String name, String description, BigDecimal price, Integer stockQty, String sku, Boolean active, List<String> images) {
        this.id = id;
        this.name = name;
        Description = description;
        this.price = price;
        this.stockQty = stockQty;
        this.sku = sku;
        this.active = active;
        this.images = images != null ? new ArrayList<String>(images) : new ArrayList<String>();
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getStockQty() {
        return stockQty;
    }

    public void setStockQty(Integer stockQty) {
        this.stockQty = stockQty;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public List<String> getImages(){
        return images;
    }
    public void setImages(List<String> images){
        this.images = images != null ? new ArrayList<String>(images) : new ArrayList<String>();
    }
}
