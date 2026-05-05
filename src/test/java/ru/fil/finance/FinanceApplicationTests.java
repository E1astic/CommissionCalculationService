package ru.fil.finance;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Import;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

@SpringBootTest
@Testcontainers
class FinanceApplicationTests {

	@Container
	@ServiceConnection  // вместо @DynamicPropertySource
	private static final PostgreSQLContainer pg = new PostgreSQLContainer<>("postgres:17");

	@Test
	void contextLoads() {
	}

}
