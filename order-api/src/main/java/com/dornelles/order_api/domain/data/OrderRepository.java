package com.dornelles.order_api.domain.data;

import com.dornelles.order_api.domain.Order;

import java.util.List;

public interface OrderRepository {
    Order save(Order order);
    List<Order> findAll();
}
