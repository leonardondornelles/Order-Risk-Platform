package com.dornelles.order_api.adapters.persistence;

import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.OrderStatus;
import com.dornelles.order_api.domain.Side;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "orders")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class OrderEntity {

    @Id
    private UUID id;

    @Column(nullable = false)
    private String symbol;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Side side;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    static OrderEntity fromDomain(Order order) {
        return new OrderEntity(order.id(), order.symbol(), order.side(), order.quantity(), order.price(), order.status());
    }

    Order toDomain() {
        return new Order(id, symbol, side, quantity, price, status);
    }
}
