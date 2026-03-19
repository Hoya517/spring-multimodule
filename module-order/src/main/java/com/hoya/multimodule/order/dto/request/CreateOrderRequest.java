package com.hoya.multimodule.order.dto.request;

public record CreateOrderRequest(Long memberId, Long productId, int quantity) {}
