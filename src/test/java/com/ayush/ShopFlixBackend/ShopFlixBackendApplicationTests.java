package com.ayush.ShopFlixBackend;

import com.ayush.ShopFlixBackend.security.JwtHelper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class ShopFlixBackendApplicationTests {

//	// Mocking the JwtHelper bean to prevent UnsatisfiedDependencyException
//	@MockBean
//	private JwtHelper jwtHelper;

	@Test
	void contextLoads() {
		// You can leave this empty. It will pass if the context loads correctly.
	}
}
