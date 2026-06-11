package com.test.eams.auth_service.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
	private Long userId;
	private String email;
	private String message;
	private String token;
}
