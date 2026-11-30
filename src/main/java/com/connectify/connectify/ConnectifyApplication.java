package com.connectify.connectify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.connectify.connectify.model.User;
import com.connectify.connectify.repository.UserRepository;
import com.connectify.connectify.service.UserService;
@SpringBootApplication
public class ConnectifyApplication {

	public static void main(String[] args) {
		
		ApplicationContext context = SpringApplication.run(ConnectifyApplication.class, args);
		UserRepository userRepository = context.getBean(UserRepository.class);

		UserService userService = context.getBean(UserService.class);

		User user = new User();

		user.setUsername("Sai");
		user.setEmail("vignesh@gmail.com");
		user.setPassword("Vignesh123");
		try{
			User savedUser = userService.registerUser(user);
			System.out.println("registration successful");
			System.out.println(savedUser.getId());
		}
		catch(IllegalArgumentException e){
			System.out.println("Registration failed: " + e.getMessage());
		}
	}

}
