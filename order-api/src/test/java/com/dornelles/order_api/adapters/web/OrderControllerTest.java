package com.dornelles.order_api.adapters.web;

import com.dornelles.order_api.application.CreateOrderUseCase;
import com.dornelles.order_api.application.ListOrdersUseCase;
import com.dornelles.order_api.domain.exceptions.InvalidOrderException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
public class OrderControllerTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    CreateOrderUseCase createOrder;

    @MockitoBean
    ListOrdersUseCase listOrder;

    @Test
    void invalidOrderReturns400() throws Exception {
        when(createOrder.execute(any())).thenThrow(new InvalidOrderException("quantity must be positive"));

        mvc.perform(post("/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"symbol":"PETR4","side":"BUY","quantity":-5,"price":38.50}
                                """))
                .andExpect(status().isBadRequest());
    }

}
