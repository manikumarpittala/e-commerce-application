package com.ecommerce.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dao.UserRepository;
import com.ecommerce.dto.UserSummaryDTO;
import com.ecommerce.exception.UserNotFoundException;
import com.ecommerce.exception.UserStatusAlreadySetException;
import com.ecommerce.model.Role;
import com.ecommerce.model.User;
import com.ecommerce.service.AdminUserService;

@Service
public class AdminUserServiceImpl implements AdminUserService{

	@Autowired
    UserRepository userRepo;

	public Page<UserSummaryDTO> getUsers(Pageable pageable){
		 Page<User> all = userRepo.findAll(pageable);
		 List<UserSummaryDTO> li = new ArrayList<>();
		 for(User user: all) {
			 UserSummaryDTO us = UserSummaryDTO.builder()
					 .email(user.getEmail())
					 .firstName(user.getFirstName())
					 .lastName(user.getLastName())
					 .id(user.getId())
					 .phone(user.getPhone())
					 .role(user.getRole())
					 .enabled(user.isEnabled())
					 .createdAt(user.getCreatedAt())
					 .build();
              li.add(us);					 
		 }
		 return new PageImpl<>(li, pageable, all.getTotalElements());
	}
    
	@Transactional
    public UserSummaryDTO updateStatus(Long id, boolean enabled, String currentAdminEmail) {
        User user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if (user.getEmail().equals(currentAdminEmail) && !enabled) {
            throw new IllegalArgumentException("You cannot disable your own account");
        }
        if (user.isEnabled() == enabled) {
            throw new UserStatusAlreadySetException(
                enabled ? "User account is already enabled"
                        : "User account is already disabled"
            );
        }
        user.setEnabled(enabled);
        return UserSummaryDTO.builder()
				 .email(user.getEmail())
				 .firstName(user.getFirstName())
				 .lastName(user.getLastName())
				 .id(user.getId())
				 .phone(user.getPhone())
				 .role(user.getRole())
				 .enabled(user.isEnabled())
				 .createdAt(user.getCreatedAt())
				 .build();
    }
	
    @Transactional
    public UserSummaryDTO updateRole(Long id, Role role, String currentAdminEmail) {
    	User user = userRepo.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        if (user.getEmail().equals(currentAdminEmail) && role != Role.ADMIN) {
            throw new IllegalArgumentException("You cannot remove your own admin role");
        }
        user.setRole(role);
        return UserSummaryDTO.builder()
				 .email(user.getEmail())
				 .firstName(user.getFirstName())
				 .lastName(user.getLastName())
				 .id(user.getId())
				 .phone(user.getPhone())
				 .role(user.getRole())
				 .enabled(user.isEnabled())
				 .createdAt(user.getCreatedAt())
				 .build();
    }
}
