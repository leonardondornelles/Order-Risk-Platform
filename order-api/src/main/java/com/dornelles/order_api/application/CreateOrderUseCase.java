package com.dornelles.order_api.application;

import com.dornelles.order_api.application.requests.CreateOrderRequest;
import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.data.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateOrderUseCase {
    private final OrderRepository orders;

    public Order execute(CreateOrderRequest request) {
        Order order = Order.create(
                request.symbol(),
                request.side(),
                request.quantity(),
                request.price()
        );
        return orders.save(order);
    }
}
