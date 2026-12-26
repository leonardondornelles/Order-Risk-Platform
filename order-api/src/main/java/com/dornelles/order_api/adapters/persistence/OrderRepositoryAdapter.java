package com.dornelles.order_api.adapters.persistence;

import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.data.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {
    private final OrderJpaRepository jpa;

    @Override
    public Order save(Order order) {
        return jpa.save(OrderEntity.fromDomain(order)).toDomain();
    }

    @Override
    public List<Order> findAll() {
        return jpa.findAll().stream().map(OrderEntity::toDomain).toList();
    }
}
