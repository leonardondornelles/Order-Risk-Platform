package com.dornelles.order_api.domain;

import com.dornelles.order_api.domain.exceptions.InvalidOrderException;

import java.math.BigDecimal;
import java.util.UUID;

public record Order(UUID id, String symbol, Side side, int quantity, BigDecimal price) {
    public Order{
        if(quantity <= 0) throw new InvalidOrderException("quantity must be positive");
        if(price.signum() <= 0) throw new InvalidOrderException("price must be positive");
    }
}
