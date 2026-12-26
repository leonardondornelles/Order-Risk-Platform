package com.dornelles.order_api.application;

import com.dornelles.order_api.application.requests.CreateOrderRequest;
import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.data.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateOrderUseCase {
    private final OrderRepository orders;

    public Order execute(CreateOrderRequest request) {
        Order order = new Order(
                UUID.randomUUID(),
                request.symbol(),
                request.side(),
                request.quantity(),
                request.price()
        );
        return orders.save(order);
    }
}
