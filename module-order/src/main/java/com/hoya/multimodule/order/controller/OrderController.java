package com.hoya.multimodule.order.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.order.domain.Order;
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
    public ResponseEntity<ApiResponse<Order>> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody CreateOrderRequest request) {
        Order order = orderService.create(request.memberId(), request.productId(), request.quantity());
        return ResponseEntity.ok(ApiResponse.ok(order));
    }

    public record CreateOrderRequest(Long memberId, Long productId, int quantity) {}
}
