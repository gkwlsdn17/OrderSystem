package com.order.service.order.controller;

import com.order.service.order.domain.Order;
import com.order.service.order.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public Order createOrder(@RequestParam String orderNo,
                             @RequestParam Integer totalAmount) {
        return orderService.createOrder(orderNo, totalAmount);
    }
}
