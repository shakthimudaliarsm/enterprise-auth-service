package com.test.eams.auth_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.test.eams.auth_service.dto.request.LoginRequest;
import com.test.eams.auth_service.dto.request.RegisterRequest;
import com.test.eams.auth_service.dto.response.AuthResponse;
import com.test.eams.auth_service.entity.Role;
import com.test.eams.auth_service.entity.User;
import com.test.eams.auth_service.exception.InvalidCredentialsException;
import com.test.eams.auth_service.exception.UserAlreadyExistsException;
import com.test.eams.auth_service.exception.UserNotFoundException;
import com.test.eams.auth_service.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

	
	private final UserRepository  userRepository;
	
	private final PasswordEncoder passwordEncoder;
	
	@Autowired
	private JWTService JWTService;
	
	@Override
	public AuthResponse register(RegisterRequest request) {
		if(userRepository.existsByEmail(request.getEmail())){
			throw new UserAlreadyExistsException("User Already Exists with Same Email "+request.getEmail());
		}
		
		User user = User.builder()
				.firstName(request.getFirstName())
				.lastName(request.getLastName())
				.email(request.getEmail())
				.password(passwordEncoder.encode(request.getPassword()))
				.role(Role.EMPLOYEE)
				.build();
		User savedUser = userRepository.save(user);
		
		return AuthResponse.builder().email(savedUser.getEmail()).userId(savedUser.getId())
				.message("User Created Successfully").build();
	}

	@Override
	public AuthResponse login(LoginRequest request) {
		User user = userRepository.findByEmail(request.getEmail()).
				orElseThrow(() -> new UserNotFoundException("Invalid Email or Password"));
		
		boolean isValid = passwordEncoder.matches(request.getPassword(), user.getPassword());
		if(!isValid){
			throw new InvalidCredentialsException("Invalid Credentials. Please try again");
		}
		String token = JWTService.generateToken(request.getEmail(), user.getRole());
		
		return AuthResponse.builder().email(request.getEmail()).message("Login Successful").token(token).build();
	}
	
	
	
	

}
