package com.hoya.multimodule.order.domain;

public class Order {

    private final Long id;
    private final Long memberId;
    private final Long productId;
    private final int quantity;
    private final long totalPrice;

    public Order(Long id, Long memberId, Long productId, int quantity, long totalPrice) {
        this.id = id;
        this.memberId = memberId;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
    }

    public Long getId() {
        return id;
    }

    public Long getMemberId() {
        return memberId;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public long getTotalPrice() {
        return totalPrice;
    }
}
