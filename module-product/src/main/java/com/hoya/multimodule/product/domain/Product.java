package com.hoya.multimodule.product.domain;

public class Product {

    private final Long id;
    private final String name;
    private final long price;

    public Product(Long id, String name, long price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getPrice() {
        return price;
    }
}
