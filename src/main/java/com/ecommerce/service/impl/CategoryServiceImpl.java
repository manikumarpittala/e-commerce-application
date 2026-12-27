package com.ecommerce.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dao.CategoryRepository;
import com.ecommerce.dto.CategoryRequestDTO;
import com.ecommerce.dto.CategoryResponseDTO;
import com.ecommerce.exception.DuplicateResourceException;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.model.Category;
import com.ecommerce.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepo;

    @Transactional
    public CategoryResponseDTO create(CategoryRequestDTO req) {
        String name = req.getName().trim();
        if (categoryRepo.existsByNameIgnoreCase(name)) {
            throw new DuplicateResourceException("Category already exists: " + name);
        }
        Category saved = categoryRepo.save(Category.builder()
                .name(name).description(req.getDescription()).build());
        return toDto(saved);
    }

    public List<CategoryResponseDTO> getAll() {
        return categoryRepo.findAll().stream().map(this::toDto).toList();
    }

    public CategoryResponseDTO getById(Long id) {
        return toDto(find(id));
    }

    @Transactional
    public CategoryResponseDTO update(Long id, CategoryRequestDTO req) {
        Category category = find(id);
        String name = req.getName().trim();
        if (categoryRepo.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new DuplicateResourceException("Category already exists: " + name);
        }
        category.setName(name);
        category.setDescription(req.getDescription());
        return toDto(category);
    }

    @Transactional
    public void delete(Long id) {
        categoryRepo.delete(find(id));
    }

    private Category find(Long id) {
        return categoryRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id " + id));
    }

    private CategoryResponseDTO toDto(Category c) {
        return new CategoryResponseDTO(c.getId(), c.getName(), c.getDescription());
    }
}
