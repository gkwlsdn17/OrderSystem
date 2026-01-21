package com.order.service.order.domain;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String orderNo;

    @Column(nullable = false)
    private Integer totalAmount;

    protected Order() {}

    public Order(String orderNo, Integer totalAmount) {
        this.orderNo = orderNo;
        this.totalAmount = totalAmount;
    }

}
