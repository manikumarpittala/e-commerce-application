package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.CategoryRequestDTO;
import com.ecommerce.dto.CategoryResponseDTO;

public interface CategoryService {

	public CategoryResponseDTO create(CategoryRequestDTO req);
	
	public List<CategoryResponseDTO> getAll();
	
	public CategoryResponseDTO getById(Long id);
	
	public CategoryResponseDTO update(Long id, CategoryRequestDTO req);
	
	public void delete(Long id);
}
