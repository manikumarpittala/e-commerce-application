package com.ecommerce.model;

import jakarta.persistence.Column;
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
@Builder
@Table(name="addresses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "users_id", nullable = false)
	    private User users;
	
	    @Column(nullable = false)
	    private String street;
	    
	    @Column(nullable = false)
	    private String city;
	    
	    @Column(nullable = false)
	    private String state;
	    
	    @Column(nullable = false)
	    private String pincode;
	    
	    @Column(nullable = false)
	    private String country;
	
	    @Builder.Default
	    private boolean isDefault= true;
	    
	}
