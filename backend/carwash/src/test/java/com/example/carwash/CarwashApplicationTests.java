package com.example.carwash;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.junit.jupiter.api.Test;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CarwashApplicationTests {

	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void contextLoads() {

		TestRestTemplate rest = new TestRestTemplate("admin", "admin123");

		ResponseEntity<String> response =
				rest.getForEntity("http://localhost:8080/api/services", String.class);

		assertEquals(200, response.getStatusCode().value());
	}
}

