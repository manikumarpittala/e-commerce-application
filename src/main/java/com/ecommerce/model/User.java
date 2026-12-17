package com.ecommerce.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String firstName;

	    @Column(nullable = false)
	    private String lastName;

	    @Column(nullable = false, unique = true)
	    private String email;

	    @Column(nullable = false)
	    private String password;

	    @Column(nullable = false, unique = true)
	    private String phone;

	    private boolean enabled = true;

	    @ManyToOne(fetch = FetchType.EAGER)
	    @JoinColumn(name = "role_id", nullable = false)
	    private Role role;

	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	    private List<Address> addresses = new ArrayList<>();

	    private LocalDateTime createdAt;
	    
	    @PrePersist
	    void onCreate() {
	        this.createdAt = LocalDateTime.now();
	    }

}
