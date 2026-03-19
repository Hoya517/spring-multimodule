package com.hoya.multimodule.payment.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.payment.client.OrderClient;
import com.hoya.multimodule.payment.domain.Payment;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final ConcurrentHashMap<Long, Payment> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final OrderClient orderClient;

    public PaymentService(OrderClient orderClient) {
        this.orderClient = orderClient;
    }

    public Payment findById(Long id) {
        Payment payment = store.get(id);
        if (payment == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return payment;
    }

    public Payment create(Long orderId) {
        long totalPrice = orderClient.getTotalPrice(orderId);
        Long id = idGenerator.getAndIncrement();
        Payment payment = new Payment(id, orderId, totalPrice);
        store.put(id, payment);
        return payment;
    }
}
