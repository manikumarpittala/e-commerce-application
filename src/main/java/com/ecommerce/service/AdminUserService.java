package com.ecommerce.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ecommerce.dto.UserSummaryDTO;
import com.ecommerce.model.Role;

public interface AdminUserService {

	public Page<UserSummaryDTO> getUsers(Pageable pageable);
	
	public UserSummaryDTO updateStatus(Long id, boolean enabled, String currentAdminEmail);
	
	public UserSummaryDTO updateRole(Long id, Role role, String currentAdminEmail);
}
