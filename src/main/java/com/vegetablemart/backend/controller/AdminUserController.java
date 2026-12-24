package com.vegetablemart.backend.controller;

import com.vegetablemart.backend.dto.admin.AdminUserResponse;
import com.vegetablemart.backend.service.AdminUserService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final AdminUserService adminUserService;

    // =========================================================
    // GET ALL CUSTOMERS
    // =========================================================

    @GetMapping
    public ResponseEntity<List<AdminUserResponse>> getAllUsers() {

        return ResponseEntity.ok(
                adminUserService.getAllUsers()
        );
    }

    // =========================================================
    // BLOCK / UNBLOCK USER
    // =========================================================

    @PutMapping("/{id}/status")
    public ResponseEntity<AdminUserResponse> toggleUserStatus(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                adminUserService.toggleUserStatus(id)
        );
    }

    // =========================================================
    // DELETE USER
    // =========================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id
    ) {

        adminUserService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}