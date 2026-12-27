package com.ecommerce.dto;

import java.time.LocalDateTime;

import com.ecommerce.model.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserSummaryDTO {

	private Long id;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
    
	private String phone;
    
	private Role role;
    
	private boolean enabled;
    
	private LocalDateTime createdAt;
	
}
