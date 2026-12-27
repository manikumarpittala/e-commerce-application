package com.ecommerce.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequestDTO {

		@NotBlank(message = "Product name is required")
	    @Size(max = 150, message = "Name must not exceed 150 characters")
	    private String name;
	
	    @Size(max = 1000, message = "Description must not exceed 1000 characters")
	    private String description;
	
	    @NotNull(message = "Price is required")
	    @Positive(message = "Price must be greater than 0")
	    @Digits(integer = 8, fraction = 2, message = "Price format is invalid")
	    private BigDecimal price;
	
	    @NotNull(message = "Quantity is required")
	    @PositiveOrZero(message = "Quantity cannot be negative")
	    private Integer quantity;
	
	    @NotNull(message = "Category is required")
	    private Long categoryId;
	
	    @Size(max = 10, message = "A product can have at most 10 images")
	    private List<@NotBlank(message = "Image URL cannot be blank")
	                 @Size(max = 500, message = "Image URL too long") String> images = new ArrayList<>();
	
}