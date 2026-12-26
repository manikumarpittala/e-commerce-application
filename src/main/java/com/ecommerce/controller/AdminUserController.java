package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.UpdateRoleRequestDTO;
import com.ecommerce.dto.UpdateStatusRequestDTO;
import com.ecommerce.dto.UserSummaryDTO;
import com.ecommerce.service.impl.AdminUserServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {

	@Autowired
    AdminUserServiceImpl adminUserService;

    @GetMapping
    public Page<UserSummaryDTO> list(@PageableDefault(size = 10) Pageable pageable) {
        return adminUserService.getUsers(pageable);
    }
    
    @PatchMapping("/{id}/status")
    public UserSummaryDTO updateStatus(@PathVariable Long id,
                                       @Valid @RequestBody UpdateStatusRequestDTO body,
                                       Authentication auth) {
        return adminUserService.updateStatus(id, body.getEnabled(), auth.getName());
    }

    @PatchMapping("/{id}/role")
    public UserSummaryDTO updateRole(@PathVariable Long id,
                                     @Valid @RequestBody UpdateRoleRequestDTO body,
                                     Authentication auth) {
        return adminUserService.updateRole(id, body.getRole(), auth.getName());
    }
}
