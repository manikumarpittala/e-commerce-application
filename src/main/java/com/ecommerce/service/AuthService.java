package com.ecommerce.service;

import com.ecommerce.dto.LoginRequestDTO;
import com.ecommerce.dto.LoginResponseDTO;
import com.ecommerce.dto.RegisterRequestDTO;
import com.ecommerce.dto.RegisterResponseDTO;

public interface AuthService {

	public RegisterResponseDTO register(RegisterRequestDTO registerRequest);
	
	public LoginResponseDTO login(LoginRequestDTO login);
	
}
