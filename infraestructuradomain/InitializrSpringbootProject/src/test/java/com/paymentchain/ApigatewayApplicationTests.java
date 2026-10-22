package com.paymentchain;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties =  { "eureka.client.enabled=false",
    "spring.cloud.gateway.enabled=false",
    "spring.main.web-application-type=reactive"})
class ApigatewayApplicationTests {

	@Test
	void contextLoads() {
	}

}
