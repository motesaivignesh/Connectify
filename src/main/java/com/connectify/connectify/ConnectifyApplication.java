package com.connectify.connectify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.connectify.connectify.model.User;
import com.connectify.connectify.repository.UserRepository;
@SpringBootApplication
public class ConnectifyApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(ConnectifyApplication.class, args);
		UserRepository userRepository =context.getBean(UserRepository.class);
		User user = new User();
		user.setUsername("vignesh");
		user.setEmail("motesaivignesh");
		user.setBio("Alone");
		userRepository.save(user);
		System.out.println("user saved successfully");
	}

}
