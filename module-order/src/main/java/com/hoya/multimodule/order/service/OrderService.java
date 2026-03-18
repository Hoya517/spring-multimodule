package com.hoya.multimodule.order.service;

import com.hoya.multimodule.common.exception.BusinessException;
import com.hoya.multimodule.common.exception.ErrorCode;
import com.hoya.multimodule.member.service.MemberService;
import com.hoya.multimodule.order.domain.Order;
import com.hoya.multimodule.product.domain.Product;
import com.hoya.multimodule.product.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final ConcurrentHashMap<Long, Order> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final MemberService memberService;
    private final ProductService productService;

    public OrderService(MemberService memberService, ProductService productService) {
        this.memberService = memberService;
        this.productService = productService;
    }

    public Order findById(Long id) {
        Order order = store.get(id);
        if (order == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND);
        }
        return order;
    }

    public Order create(Long memberId, Long productId, int quantity) {
        memberService.findById(memberId);
        Product product = productService.findById(productId);

        long totalPrice = product.getPrice() * quantity;
        Long id = idGenerator.getAndIncrement();
        Order order = new Order(id, memberId, productId, quantity, totalPrice);
        store.put(id, order);
        return order;
    }
}
