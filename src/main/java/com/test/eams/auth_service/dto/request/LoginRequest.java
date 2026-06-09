package com.test.eams.auth_service.dto.request;

import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {	
	@Email(message="Invalid Email Format")
	@NotBlank(message="Email is required")
	private String email;
	@NotBlank(message="Password is required")
	private String password;
}
