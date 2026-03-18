package com.hoya.multimodule.product.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.product.domain.Product;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    private final ConcurrentHashMap<Long, Product> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public Product findById(Long id) {
        Product product = store.get(id);
        if (product == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return product;
    }

    public Product create(String name, long price) {
        Long id = idGenerator.getAndIncrement();
        Product product = new Product(id, name, price);
        store.put(id, product);
        return product;
    }
}
