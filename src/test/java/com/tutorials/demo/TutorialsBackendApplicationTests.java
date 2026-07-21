package com.tutorials.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
		"DB_URL=jdbc:h2:mem:testdb",
		"DB_USERNAME=sa",
		"DB_PASSWORD="
})
class TutorialsBackendApplicationTests {

	@Test
	void contextLoads() {
	}

}
