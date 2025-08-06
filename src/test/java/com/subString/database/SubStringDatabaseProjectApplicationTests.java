package com.subString.database;

import com.subString.database.Dao.UserDao;
import com.subString.database.Entity.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Random;

@SpringBootTest
class SubStringDatabaseProjectApplicationTests {

	@Autowired
	 private UserDao userService;


	@Test
	void userTest(){

		User user = new User();
		user.setUserId(new Random().nextInt(10000));
		user.setName("Abhijeet");
		user.setEmail("Abhijeet@gmail.com");
		user.setPassword("Abhijeet");
		user.setCity("Delhi");
		user.setSalary(20000);
		int row = userService.saveUser(user);

		Assertions.assertEquals(1,row);

	}

}
