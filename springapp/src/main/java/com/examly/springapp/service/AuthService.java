package com.examly.springapp.service;

import com.examly.springapp.dto.JwtResponse;
import com.examly.springapp.dto.LoginRequest;
import com.examly.springapp.dto.RegisterRequest;

public interface AuthService {
	JwtResponse register(RegisterRequest request);

	JwtResponse login(LoginRequest request);
}
