package com.dornelles.order_api.domain;

import com.dornelles.order_api.domain.exceptions.InvalidOrderException;

import java.math.BigDecimal;
import java.util.UUID;

public record Order(UUID id, String symbol, Side side, int quantity, BigDecimal price, OrderStatus status) {
    public Order {
        if (quantity <= 0) throw new InvalidOrderException("quantity must be positive");
        if (price.signum() <= 0) throw new InvalidOrderException("price must be positive");
    }

    public static Order create(String symbol, Side side, int quantity, BigDecimal price) {
        return new Order(UUID.randomUUID(), symbol, side, quantity, price, OrderStatus.PENDING);
    }
}
