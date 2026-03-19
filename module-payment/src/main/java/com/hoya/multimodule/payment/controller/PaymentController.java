package com.hoya.multimodule.payment.controller;

import com.hoya.multimodule.common.response.ApiResponse;
import com.hoya.multimodule.payment.dto.request.CreatePaymentRequest;
import com.hoya.multimodule.payment.dto.response.PaymentResponse;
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
    public ResponseEntity<ApiResponse<PaymentResponse>> getPayment(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok(paymentService.findById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> createPayment(@RequestBody CreatePaymentRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(paymentService.create(request.orderId())));
    }
}
