package com.hoya.multimodule.order.dto.response;

public record OrderResponse(Long id, Long memberId, Long productId, int quantity, long totalPrice) {}
