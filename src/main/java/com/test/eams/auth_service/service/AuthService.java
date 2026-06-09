package com.test.eams.auth_service.service;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import com.test.eams.auth_service.dto.request.LoginRequest;
import com.test.eams.auth_service.dto.request.RegisterRequest;
import com.test.eams.auth_service.dto.response.AuthResponse;


public interface AuthService {
	
	AuthResponse register(RegisterRequest request);
	AuthResponse login(LoginRequest request);
}
