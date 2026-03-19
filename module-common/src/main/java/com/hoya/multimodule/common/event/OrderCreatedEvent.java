package com.hoya.multimodule.common.event;

public record OrderCreatedEvent(Long orderId, Long memberId, Long productId, int quantity, long totalPrice) {}
