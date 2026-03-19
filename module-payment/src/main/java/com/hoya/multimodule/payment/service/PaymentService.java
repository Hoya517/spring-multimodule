package com.hoya.multimodule.payment.service;

import com.hoya.multimodule.common.event.OrderCreatedEvent;
import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.payment.domain.Payment;
import com.hoya.multimodule.payment.dto.response.PaymentResponse;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final ConcurrentHashMap<Long, Payment> store = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Long, Long> orderPriceCache = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @KafkaListener(topics = "order.created", groupId = "payment-service")
    public void handleOrderCreated(OrderCreatedEvent event) {
        orderPriceCache.put(event.orderId(), event.totalPrice());
    }

    public PaymentResponse findById(Long id) {
        Payment payment = store.get(id);
        if (payment == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return new PaymentResponse(payment.getId(), payment.getOrderId(), payment.getAmount());
    }

    public PaymentResponse create(Long orderId) {
        Long totalPrice = orderPriceCache.get(orderId);
        if (totalPrice == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        Long id = idGenerator.getAndIncrement();
        Payment payment = new Payment(id, orderId, totalPrice);
        store.put(id, payment);
        return new PaymentResponse(payment.getId(), payment.getOrderId(), payment.getAmount());
    }
}
