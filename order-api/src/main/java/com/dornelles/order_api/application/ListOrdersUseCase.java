package com.dornelles.order_api.application;

import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.data.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListOrdersUseCase {
    private final OrderRepository orders;

    public List<Order> execute() {
        return orders.findAll();
    }
}
