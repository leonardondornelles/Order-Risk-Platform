package com.dornelles.order_api.model;

import java.math.BigDecimal;

public record Order(
        Long id,
        String symbol,
        String side,
        int quantity,
        BigDecimal price
) {
}
