package com.examly.springapp.service;

import com.examly.springapp.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
	User registerUser(User user);

	User loginUser(String email, String password);

	List<User> getAllUsers();

	Optional<User> getUserById(Long id);

	User updateUser(Long id, User user);

	void deleteUser(Long id);
}
