package com.order.service.order.service;

import com.order.service.order.domain.Order;
import com.order.service.order.event.OrderCreatedEvent;
import com.order.service.order.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public Order createOrder(String orderNo, Integer totalAmount) {
        Order order = new Order(orderNo, totalAmount);

        applicationEventPublisher.publishEvent(
                new OrderCreatedEvent(order.getId(), order.getOrderNo(), order.getTotalAmount())
        );

        return orderRepository.save(order);
    }

}
