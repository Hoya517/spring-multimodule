package com.hoya.multimodule.payment.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.payment.domain.Payment;
import com.hoya.multimodule.payment.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Payment>> getPayment(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(paymentService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Payment>> createPayment(@RequestBody CreatePaymentRequest request) {
        Payment payment = paymentService.create(request.orderId());
        return ResponseEntity.ok(ApiResponse.ok(payment));
    }

    public record CreatePaymentRequest(Long orderId) {}
}
