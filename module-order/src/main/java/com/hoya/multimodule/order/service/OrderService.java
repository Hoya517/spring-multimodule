package com.hoya.multimodule.order.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.order.client.MemberClient;
import com.hoya.multimodule.order.client.ProductClient;
import com.hoya.multimodule.order.domain.Order;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final ConcurrentHashMap<Long, Order> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final MemberClient memberClient;
    private final ProductClient productClient;

    public OrderService(MemberClient memberClient, ProductClient productClient) {
        this.memberClient = memberClient;
        this.productClient = productClient;
    }

    public Order findById(Long id) {
        Order order = store.get(id);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return order;
    }

    public Order create(Long memberId, Long productId, int quantity) {
        memberClient.validateExists(memberId);
        long price = productClient.getPrice(productId);

        long totalPrice = price * quantity;
        Long id = idGenerator.getAndIncrement();
        Order order = new Order(id, memberId, productId, quantity, totalPrice);
        store.put(id, order);
        return order;
    }
}
