package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.admin.AdminUserResponse;

import java.util.List;

public interface AdminUserService {

    List<AdminUserResponse> getAllUsers();

    AdminUserResponse toggleUserStatus(Long id);

    void deleteUser(Long id);
}