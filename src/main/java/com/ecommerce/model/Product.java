package com.ecommerce.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	
	    @Column(nullable = false, length = 150)
	    private String name;
	
	    @Column(length = 1000)
	    private String description;
	
	    @Column(nullable = false, precision = 10, scale = 2)
	    private BigDecimal price;
	
	    @Column(nullable = false)
	    private Integer quantity;
	
	    @ManyToOne(fetch = FetchType.LAZY, optional = false)
	    @JoinColumn(name = "category_id", nullable = false)
	    private Category category;
	    
	    @ElementCollection
	    @CollectionTable(name = "product_images",
	            joinColumns = @JoinColumn(name = "product_id"))
	    @Column(name = "image_url", nullable = false, length = 500)
	    @Builder.Default
	    private List<String> images = new ArrayList<>();

	    @Column(nullable = false, columnDefinition = "boolean default true")
	    @Builder.Default
	    private boolean active = true;
	    
}