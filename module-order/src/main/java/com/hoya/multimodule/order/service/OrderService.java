package com.hoya.multimodule.order.service;

import com.hoya.multimodule.common.event.OrderCreatedEvent;
import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.order.client.MemberClient;
import com.hoya.multimodule.order.client.ProductClient;
import com.hoya.multimodule.order.domain.Order;
import com.hoya.multimodule.order.dto.response.OrderResponse;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private static final String ORDER_CREATED_TOPIC = "order.created";

    private final ConcurrentHashMap<Long, Order> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final MemberClient memberClient;
    private final ProductClient productClient;
    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public OrderService(MemberClient memberClient, ProductClient productClient,
                        KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate) {
        this.memberClient = memberClient;
        this.productClient = productClient;
        this.kafkaTemplate = kafkaTemplate;
    }

    public OrderResponse findById(Long id) {
        Order order = store.get(id);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return new OrderResponse(order.getId(), order.getMemberId(), order.getProductId(), order.getQuantity(), order.getTotalPrice());
    }

    public OrderResponse create(Long memberId, Long productId, int quantity) {
        memberClient.validateExists(memberId);
        long price = productClient.getPrice(productId);

        long totalPrice = price * quantity;
        Long id = idGenerator.getAndIncrement();
        Order order = new Order(id, memberId, productId, quantity, totalPrice);
        store.put(id, order);

        kafkaTemplate.send(ORDER_CREATED_TOPIC, String.valueOf(id),
                new OrderCreatedEvent(id, memberId, productId, quantity, totalPrice));

        return new OrderResponse(order.getId(), order.getMemberId(), order.getProductId(), order.getQuantity(), order.getTotalPrice());
    }
}
