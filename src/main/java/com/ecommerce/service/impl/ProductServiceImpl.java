package com.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dao.CategoryRepository;
import com.ecommerce.dao.ProductRepository;
import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.model.Category;
import com.ecommerce.model.Product;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl {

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
	
	    private ProductResponseDTO toDto(Product p) {
	        return new ProductResponseDTO(
	                p.getId(), p.getName(), p.getDescription(), p.getPrice(), p.getQuantity(),
	                p.getCategory().getId(), p.getCategory().getName(),
	                List.copyOf(p.getImages()));
	    }
	
}
