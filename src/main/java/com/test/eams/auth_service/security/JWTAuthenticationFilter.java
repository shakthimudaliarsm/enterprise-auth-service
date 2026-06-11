package com.test.eams.auth_service.security;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.endpoint.SecurityContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.test.eams.auth_service.entity.User;
import com.test.eams.auth_service.repository.UserRepository;
import com.test.eams.auth_service.service.JWTService;

import io.jsonwebtoken.lang.Collections;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("JWT Filter Called");
		String authHeader = request.getHeader("Authorization");
		if(authHeader == null || !authHeader.startsWith("Bearer"))
		{
			filterChain.doFilter(request, response);
			return;
		}
		
		String authToken = authHeader.substring(7);
		String authMail = jwtService.extractUserName(authToken);
		Optional<User> user = userRepository.findByEmail(authMail);
		if(user.isPresent() && SecurityContextHolder.getContext().getAuthentication() == null) {
			System.out.print(user.get().getEmail());
			UsernamePasswordAuthenticationToken userPasswordAuthToken = new 
					UsernamePasswordAuthenticationToken(user.get(), null, List.of( new SimpleGrantedAuthority("ROLE_EMPLOYEE")));
			
			SecurityContextHolder.getContext().setAuthentication(userPasswordAuthToken);
		}
		
		filterChain.doFilter(request, response);
		
	}
	
}
