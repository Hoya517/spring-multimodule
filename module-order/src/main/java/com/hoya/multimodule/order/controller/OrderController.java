package com.hoya.multimodule.order.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.order.dto.request.CreateOrderRequest;
import com.hoya.multimodule.order.dto.response.OrderResponse;
import com.hoya.multimodule.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(@RequestBody CreateOrderRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.create(request.memberId(), request.productId(), request.quantity())));
    }
}
