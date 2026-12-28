package com.dornelles.order_api;

import com.dornelles.order_api.application.CreateOrderUseCase;
import com.dornelles.order_api.application.ListOrdersUseCase;
import com.dornelles.order_api.application.requests.CreateOrderRequest;
import com.dornelles.order_api.domain.Order;
import com.dornelles.order_api.domain.OrderStatus;
import com.dornelles.order_api.domain.Side;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.postgresql.PostgreSQLContainer;
import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

@SpringBootTest
class OrderApiApplicationTests {

	@Container
	@ServiceConnection
	static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17");

	@Autowired
	CreateOrderUseCase createOrder;

	@Autowired
	ListOrdersUseCase listOrders;

	@Test
	void savesAndListsOrder(){
		Order created = createOrder.execute(
				new CreateOrderRequest("PETR4", Side.BUY,100, new BigDecimal("38.50")));
		assertThat(listOrders.execute()).extracting(Order::id).contains(created.id());
		assertThat(created.status()).isEqualTo(OrderStatus.PENDING);
	}

}
