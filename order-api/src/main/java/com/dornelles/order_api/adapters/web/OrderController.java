package com.dornelles.order_api.adapters.web;

import com.dornelles.order_api.application.CreateOrderUseCase;
import com.dornelles.order_api.application.ListOrdersUseCase;
import com.dornelles.order_api.application.requests.CreateOrderRequest;
import com.dornelles.order_api.domain.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class OrderController {
    private final ListOrdersUseCase listOrdersUseCase;
    private final CreateOrderUseCase createOrderUseCase;

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return listOrdersUseCase.execute();
    }

    @PostMapping("/orders")
    @ResponseStatus(HttpStatus.CREATED)
    public Order submitOrder(@RequestBody CreateOrderRequest request) {
        return createOrderUseCase.execute(request);
    }
}
