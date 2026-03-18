package com.hoya.multimodule.payment.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.order.domain.Order;
import com.hoya.multimodule.order.service.OrderService;
import com.hoya.multimodule.payment.domain.Payment;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final ConcurrentHashMap<Long, Payment> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final OrderService orderService;

    public PaymentService(OrderService orderService) {
        this.orderService = orderService;
    }

    public Payment findById(Long id) {
        Payment payment = store.get(id);
        if (payment == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return payment;
    }

    public Payment create(Long orderId) {
        Order order = orderService.findById(orderId);
        Long id = idGenerator.getAndIncrement();
        Payment payment = new Payment(id, orderId, order.getTotalPrice());
        store.put(id, payment);
        return payment;
    }
}
