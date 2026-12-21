package com.ecommerce.service;

import com.ecommerce.dto.RegisterRequestDTO;
import com.ecommerce.dto.RegisterResponseDTO;

public interface AuthService {

	public RegisterResponseDTO register(RegisterRequestDTO registerRequest);
	
}
