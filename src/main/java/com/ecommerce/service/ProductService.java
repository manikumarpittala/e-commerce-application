package com.ecommerce.service;

import java.io.IOException;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.dto.PageResponse;
import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;

public interface ProductService {

	public ProductResponseDTO create(ProductRequestDTO req);
	
	public ProductResponseDTO update(Long id, ProductRequestDTO req);
	
	public void delete(Long id);
	
	public PageResponse<ProductResponseDTO> getAll(Pageable pageable);
	
	public ProductResponseDTO addImages(Long id, List<MultipartFile> files) throws IOException ;
	
	public PageResponse<ProductResponseDTO> search(String name, Pageable pageable);
	
	public PageResponse<ProductResponseDTO> getByCategory(Long categoryId, Pageable pageable);
}
