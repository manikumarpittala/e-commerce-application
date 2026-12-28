package com.ecommerce.service;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;

public interface ProductService {

	public ProductResponseDTO create(ProductRequestDTO req);
	
	public ProductResponseDTO update(Long id, ProductRequestDTO req);
	
}
