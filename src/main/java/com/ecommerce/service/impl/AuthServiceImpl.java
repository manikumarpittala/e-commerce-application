package com.ecommerce.service.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.dao.UserRepository;
import com.ecommerce.dto.RegisterRequestDTO;
import com.ecommerce.dto.RegisterResponseDTO;
import com.ecommerce.dto.ShippingAddressRequestDTO;
import com.ecommerce.exception.EmailAlreadyExistsException;
import com.ecommerce.model.Address;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;
import com.ecommerce.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService{

	@Autowired
	UserRepository userRepo;
	
	@Autowired
	PasswordEncoder passEnco;
	
	
	@Override
	public RegisterResponseDTO register(RegisterRequestDTO registerRequest) {
         String email = registerRequest.getEmail().trim().toLowerCase();
         if(userRepo.existsByEmail(email)) {
        	 throw new EmailAlreadyExistsException(email);
         }
         String password = registerRequest.getPassword();
    	 String encodedPassword = passEnco.encode(password);
         User user = User.builder()
        		 .firstName(registerRequest.getFirstName())
        		 .lastName(registerRequest.getLastName())
        		 .email(registerRequest.getEmail())
        		 .phone(registerRequest.getPhone())
        		 .enabled(true)
        		 .role(Role.CUSTOMER)
        		 .password(encodedPassword)
        		 .addresses(new ArrayList<>())
        		 .build();
        		
         ShippingAddressRequestDTO shippingAddress = registerRequest.getShippingAddress();
         Address address = Address.builder()
			        		 .street(shippingAddress.getStreet())
			                 .city(shippingAddress.getCity())
			                 .state(shippingAddress.getState())
			                 .pincode(shippingAddress.getPincode())
			                 .country(shippingAddress.getCountry())
			                 .users(user)
			                 .build();
         user.getAddresses().add(address);
         User savedUser = userRepo.save(user);
         return new RegisterResponseDTO(
                 savedUser.getId(),
                 savedUser.getFirstName(),
                 savedUser.getLastName(),
                 savedUser.getEmail());
     }

}
