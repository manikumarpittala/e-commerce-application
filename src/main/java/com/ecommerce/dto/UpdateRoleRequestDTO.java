package com.ecommerce.dto;

import com.ecommerce.model.Role;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRoleRequestDTO {

     @NotNull(message = "Role is required")
     private Role role;
	
}
