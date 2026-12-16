package com.example.twistyecommerce.product.store;

import com.example.twistyecommerce.product.model.Product;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryProductStore {
    private final ConcurrentHashMap<Long, Product> products = new ConcurrentHashMap<>();

    private final IdGenerator idGenerator;

    public InMemoryProductStore(IdGenerator idGenerator) {
        this.idGenerator = idGenerator;
    }

    public Product save(Product product){
        if(product.getId() == null){
            product.setId(idGenerator.nextId());
        }
        products.put(product.getId(), product);
        return product;
    }

    public Optional<Product> findById(Long id){
        return Optional.ofNullable(products.get(id));
    }

    public List<Product> findAll(){
        return List.copyOf(products.values());
    }

    public boolean deleteById(Long id){
        return products.remove(id) != null;
    }

    public int count(){
        return products.size();
    }
}



