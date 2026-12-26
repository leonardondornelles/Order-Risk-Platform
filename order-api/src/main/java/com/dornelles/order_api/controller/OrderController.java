package com.dornelles.order_api.controller;

import com.dornelles.order_api.model.Order;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
public class OrderController {

    @GetMapping("/orders")
    public List<Order> getOrders(){
        List<Order> lista = new ArrayList<>();
        Order test1 = new Order(1L, "PETR4", "BUY", 100, new BigDecimal("38.50"));
        Order test2 = new Order(2L, "NVIDIA", "BUY", 100, new BigDecimal("38.50"));
        lista.add(test1);
        lista.add(test2);
        return lista;
    }
}
