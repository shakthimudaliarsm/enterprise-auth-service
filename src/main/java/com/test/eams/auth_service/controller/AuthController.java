package com.test.eams.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.eams.auth_service.dto.request.RegisterRequest;
import com.test.eams.auth_service.dto.response.AuthResponse;
import com.test.eams.auth_service.service.AuthService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
	
	@Autowired
	private AuthService authService;
	
	/*@GetMapping("register")
	public RequestEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
		return ResponseEntity.ok(AuthService.register(request));
		
	}*/
}
