package com.dornelles.order_api.application.requests;

import com.dornelles.order_api.domain.Side;

import java.math.BigDecimal;

public record CreateOrderRequest(String symbol, Side side, int quantity, BigDecimal price) {
}
