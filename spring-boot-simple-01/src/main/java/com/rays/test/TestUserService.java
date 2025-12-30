package com.rays.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.rays.dto.UserDTO;
import com.rays.service.UserService;


/**
 * @RunWith Ye annotation JUnit ko Spring Framework ke sath integrate karta hai
 * @SpringBootTest Pure Spring Boot application ko load karta hai 
 * jese ki DB , Service , dao ,controller , sab kuch load hota hai 
 *
 */
@RunWith(SpringRunner.class)
@SpringBootTest
public class TestUserService {

	@Autowired
	private UserService userService;

	@Test
	public void testAdd() {

		UserDTO dto = new UserDTO();
		dto.setFirstName("rohit");
		dto.setLastName("singh");
		dto.setLoginId("rohit@gmail.com");
		dto.setPassword("1234");

		long pk = userService.add(dto);

		dto = userService.get(pk);

		assertNotNull("data added", dto);
	}

	@Test
	public void testUpdate() {
		UserDTO dto = new UserDTO();
		dto.setId(1L);
		dto.setPassword("123");

		userService.update(dto);

		dto = userService.get(1);

		assertEquals("123", dto.getPassword());
	}

	@Test
	public void testDelete() {

		userService.delete(5L);

		UserDTO dto = userService.get(5);

		assertNull("data deleted", dto);
	}

}
