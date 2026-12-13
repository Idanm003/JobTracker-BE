package com.idanm003.applyd;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class ApplydApplicationTests {

	@Test
	void contextLoads() {
	}

}
