package com.order.service.order.event;

import lombok.Getter;

@Getter
public class OrderCreatedEvent {

    private final Long orderId;
    private final String orderNo;
    private final Integer totalAmount;

    public OrderCreatedEvent(Long orderId, String orderNo, Integer totalAmount) {
        this.orderId = orderId;
        this.orderNo = orderNo;
        this.totalAmount = totalAmount;
    }

}
