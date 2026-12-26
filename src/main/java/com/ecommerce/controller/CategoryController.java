package com.ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.CategoryRequestDTO;
import com.ecommerce.dto.CategoryResponseDTO;
import com.ecommerce.service.impl.CategoryServiceImpl;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

	    private final CategoryServiceImpl categoryService;
	
	    @GetMapping
	    public List<CategoryResponseDTO> getAll() { return categoryService.getAll(); }
	
	    @GetMapping("/{id}")
	    public CategoryResponseDTO getById(@PathVariable Long id) { return categoryService.getById(id); }
	
	    @PreAuthorize("hasRole('ADMIN')")
	    @PostMapping
	    public ResponseEntity<CategoryResponseDTO> create(@Valid @RequestBody CategoryRequestDTO req) {
	        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.create(req));
	    }
	
	    @PreAuthorize("hasRole('ADMIN')")
	    @PutMapping("/{id}")
	    public CategoryResponseDTO update(@PathVariable Long id, @Valid @RequestBody CategoryRequestDTO req) {
	        return categoryService.update(id, req);
	    }
	
	    @PreAuthorize("hasRole('ADMIN')")
	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) {
	        categoryService.delete(id);
	        return ResponseEntity.noContent().build();
	    }
}