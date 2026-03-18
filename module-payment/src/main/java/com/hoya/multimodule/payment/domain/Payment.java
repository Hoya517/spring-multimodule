package com.hoya.multimodule.payment.domain;

public class Payment {

    private final Long id;
    private final Long orderId;
    private final long amount;

    public Payment(Long id, Long orderId, long amount) {
        this.id = id;
        this.orderId = orderId;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public long getAmount() {
        return amount;
    }
}
