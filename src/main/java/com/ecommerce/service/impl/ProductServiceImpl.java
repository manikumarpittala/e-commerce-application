package com.ecommerce.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dao.CategoryRepository;
import com.ecommerce.dao.ProductRepository;
import com.ecommerce.dto.PageResponse;
import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.model.Category;
import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

		final ProductRepository productRepo;
		
		final CategoryRepository categoryRepo;
		
	    @Transactional
	    public ProductResponseDTO create(ProductRequestDTO req) {
	        Category category = categoryRepo.findById(req.getCategoryId())
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Category not found with id " + req.getCategoryId()));
	
	        Product product = Product.builder()
	                .name(req.getName().trim())
	                .description(req.getDescription())
	                .price(req.getPrice())
	                .quantity(req.getQuantity())
	                .category(category)
	                .build();
	
	        if (req.getImages() != null) {
	            product.getImages().addAll(req.getImages());
	        }
	
	        return toDto(productRepo.save(product));
	    }
	    
	    @Transactional
	    public ProductResponseDTO update(Long id, ProductRequestDTO req) {
	        Product product = productRepo.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));

	        Category category = categoryRepo.findById(req.getCategoryId())
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Category not found with id " + req.getCategoryId()));

	        product.setName(req.getName().trim());
	        product.setDescription(req.getDescription());
	        product.setPrice(req.getPrice());
	        product.setQuantity(req.getQuantity());
	        product.setCategory(category);

	        product.getImages().clear();
	        if (req.getImages() != null) {
	            product.getImages().addAll(req.getImages());
	        }

	        return toDto(product);
	    }
	    
	    @Transactional
	    public void delete(Long id) {
	        Product product = productRepo.findByIdAndActiveTrue(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));
	        product.setActive(false);
	    }
	
	    private ProductResponseDTO toDto(Product p) {
	        return new ProductResponseDTO(
	                p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getQuantity(),
	                p.getCategory().getId(), p.getCategory().getName(),
	                List.copyOf(p.getImages()),
	                p.isActive());
	    }
	    
	    @Transactional(readOnly = true)
	    public PageResponse<ProductResponseDTO> getAll(Pageable pageable) {
	        Page<ProductResponseDTO> page =
	           productRepo.findByActiveTrue(pageable).map(this::toDto);
	             return PageResponse.from(page);
	    }
}
