package com.example.twistyecommerce.product.store;

import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Component;

@Component
public class IdGenerator {
    private final AtomicLong Counter = new AtomicLong(0);

    Long nextId(){
        return Counter.incrementAndGet();
    }
}