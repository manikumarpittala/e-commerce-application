package com.ecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDTO {
 
	    @NotBlank(message = "First name is required")
	    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
	    private String firstName;
	
	    @NotBlank(message = "Last name is required")
	    @Size(min = 1, max = 50, message = "Last name must not exceed 50 characters")
	    private String lastName;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Email must be a valid email address")
	    @Size(max = 255, message = "Email must not exceed 255 characters")
	    private String email;

	    @NotNull(message = "Phone Number is required")
	    @Valid
	    private String phone;
	    
	    @NotBlank(message = "Password is required")
	    @Size(min = 8, max = 64, message = "Password must be between 8 and 64 characters")
	    @Pattern(
	        regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\w\\s]).+$",
	        message = "Password must contain an uppercase letter, a lowercase letter, a digit, and a special character"
	    )
	    private String password;

	    @NotNull(message = "Shipping address is required")
	    @Valid
	    private ShippingAddressRequestDTO shippingAddress;
	    
}
	
