package com.examly.springapp.serviceimpl;

import com.examly.springapp.entity.User;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.UserService;
import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public User registerUser(User user) {
		user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
		return userRepository.save(user);
	}

	@Override
	public User loginUser(String email, String password) {
		return userRepository.findByEmail(email)
				.filter(user -> passwordEncoder.matches(password, user.getPasswordHash()))
				.orElse(null);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public Optional<User> getUserById(Long id) {
		return userRepository.findById(id);
	}

	@Override
	public User updateUser(Long id, User user) {
		return userRepository.findById(id)
				.map(existing -> {
					existing.setName(user.getName());
					existing.setEmail(user.getEmail());
					if (user.getPasswordHash() != null && !user.getPasswordHash().isBlank()) {
						existing.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
					}
					existing.setRole(user.getRole());
					return userRepository.save(existing);
				})
				.orElse(null);
	}

	@Override
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
}
