package com.ecommerce.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.dto.PageResponse;
import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.service.impl.ProductServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
	
	    private final ProductServiceImpl productService;

	    @PreAuthorize("hasRole('ADMIN')")
	    @PostMapping
	    public ResponseEntity<ProductResponseDTO> create(@Valid @RequestBody ProductRequestDTO req) {
	        return ResponseEntity.status(HttpStatus.CREATED).body(productService.create(req));
	    }
	
	    @PreAuthorize("hasRole('ADMIN')")
	    @PutMapping("/{id}")
	    public ProductResponseDTO update(@PathVariable Long id,
	                                     @Valid @RequestBody ProductRequestDTO req) {
	        return productService.update(id, req);
	    }
	    
	    @PreAuthorize("hasRole('ADMIN')")
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        productService.delete(id);
	        return ResponseEntity.noContent().build();
	    }
	    
	    @GetMapping
	    public PageResponse<ProductResponseDTO> getAll(
	            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
	            return productService.getAll(pageable);
	    }
	    
	    @PreAuthorize("hasRole('ADMIN')")
	    @PostMapping(value = "/{id}/images", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	    public ProductResponseDTO uploadImages(
	            @PathVariable Long id,
	            @RequestParam("files") List<MultipartFile> files) throws IOException {
     	        return productService.addImages(id, files);
	    }
	    
	    @GetMapping("/search")
	    public PageResponse<ProductResponseDTO> search(
	            @RequestParam String name,
	            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
	        return productService.search(name, pageable);
	    }
	    
	    @GetMapping("/category/{categoryId}")
	    public PageResponse<ProductResponseDTO> getByCategory(
	            @PathVariable Long categoryId,
	            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
	        return productService.getByCategory(categoryId, pageable);
	    }
}