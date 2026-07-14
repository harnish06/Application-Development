package com.examly.springapp.serviceimpl;

import com.examly.springapp.dto.JwtResponse;
import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.RegisterRequest;
import com.examly.springapp.config.JwtUtil;
import com.examly.springapp.entity.User;
import com.examly.springapp.enums.Role;
import com.examly.springapp.service.AuthService;
import com.examly.springapp.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
	private final UserService userService;
	private final JwtUtil jwtUtil;

	public AuthServiceImpl(UserService userService, JwtUtil jwtUtil) {
		this.userService = userService;
		this.jwtUtil = jwtUtil;
	}

	@Override
	public JwtResponse register(RegisterRequest request) {
		User user = User.builder()
				.name(request.getName())
				.email(request.getEmail())
				.passwordHash(request.getPassword())
				.role(Role.CUSTOMER)
				.build();
		User savedUser = userService.registerUser(user);
		return new JwtResponse(jwtUtil.generateToken(savedUser.getEmail(), savedUser.getRole()), savedUser.getRole());
	}

	@Override
	public JwtResponse login(LoginRequest request) {
		User user = userService.loginUser(request.getEmail(), request.getPassword());
		if (user == null) {
			return null;
		}
		return new JwtResponse(jwtUtil.generateToken(user.getEmail(), user.getRole()), user.getRole());
	}
}
