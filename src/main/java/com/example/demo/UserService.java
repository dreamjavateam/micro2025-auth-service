package com.example.demo;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

	// Temporary In-Memory Users (replace with DB later)
	private final List<User> users = List.of(new User("admin", "admin123", "ADMIN"),
			new User("sunanda", "1234", "USER"), new User("ram", "ram123", "USER"));

	public User validateUser(String username, String password) {
		return users.stream().filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
				.findFirst().orElse(null);
	}
}
