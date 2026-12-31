package com.ecommerce.service.impl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.dao.CategoryRepository;
import com.ecommerce.dao.ProductRepository;
import com.ecommerce.dto.PageResponse;
import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.exception.BadRequestException;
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
	        Product product = productRepo.findByIdAndActiveTrue(id)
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
	           productRepo.findByActiveTrue(safePageable(pageable)).map(this::toDto);
	             return PageResponse.from(page);
	    }
	    
	    @Value("${app.upload.dir}")
	    private String uploadDir;

	    @Transactional
	    public ProductResponseDTO addImages(Long id, List<MultipartFile> files) throws IOException {
	        Product product = productRepo.findByIdAndActiveTrue(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id " + id));

	        Path dir = Paths.get(uploadDir).toAbsolutePath();
	        Files.createDirectories(dir);

	        for (MultipartFile file : files) {
	            String type = file.getContentType();
	            if (type == null || !type.startsWith("image/")) {
	                throw new BadRequestException("Only image files are allowed");
	            }
	            String name = UUID.randomUUID() + "_" + StringUtils.cleanPath(file.getOriginalFilename());
	            Files.copy(file.getInputStream(), dir.resolve(name));
	            product.getImages().add("/uploads/" + name);
	        }
	        return toDto(product);
	    }
	    
	    @Transactional(readOnly = true)
	    public PageResponse<ProductResponseDTO> search(String name, Pageable pageable) {
	        if (name == null || name.trim().isEmpty()) {
	            throw new BadRequestException("Search text is required");
	        }
	        return PageResponse.from(
	                productRepo.searchByName(name.trim(),safePageable(pageable)).map(this::toDto));
	    }
	    
	    @Transactional(readOnly = true)
	    public PageResponse<ProductResponseDTO> getByCategory(Long categoryId, Pageable pageable) {
	        if (!categoryRepo.existsById(categoryId)) {
	            throw new ResourceNotFoundException("Category not found with id " + categoryId);
	        }
	        return PageResponse.from(
	                productRepo.findByCategoryIdAndActiveTrue(categoryId, safePageable(pageable)).map(this::toDto));
	    }
	    
	    private static final Set<String> SORTABLE_FIELDS = Set.of("price", "name", "id");

	    private Pageable safePageable(Pageable pageable) {
	        for (Sort.Order order : pageable.getSort()) {
	            if (!SORTABLE_FIELDS.contains(order.getProperty())) {
	                throw new BadRequestException(
	                        "Cannot sort by '" + order.getProperty() + "'. Allowed: price, name");
	            }
	        }

	        Sort sort = pageable.getSort().isSorted()
	                ? Sort.by(pageable.getSort().stream()
	                        .map(o -> o.getProperty().equals("name") ? o.ignoreCase() : o)
	                        .toList())
	                : Sort.by("id");

	        return PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);
	    }
}
