package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.admin.AdminUserResponse;
import com.vegetablemart.backend.entity.User;
import com.vegetablemart.backend.repository.OrderRepository;
import com.vegetablemart.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    @Override
    public List<AdminUserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()

                // Admin ko customer list me nahi dikhana
                .filter(user ->
                        user.getRole() != null &&
                                user.getRole().name().equals("CUSTOMER")
                )

                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AdminUserResponse toggleUserStatus(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        // Admin ko block/unblock nahi karna
        if (user.getRole() != null &&
                user.getRole().name().equals("ADMIN")) {

            throw new RuntimeException(
                    "Admin user status cannot be changed"
            );
        }

        user.setActive(!user.getActive());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found")
                );

        // Admin ko delete nahi karna
        if (user.getRole() != null &&
                user.getRole().name().equals("ADMIN")) {

            throw new RuntimeException(
                    "Admin user cannot be deleted"
            );
        }

        userRepository.delete(user);
    }

    private AdminUserResponse mapToResponse(User user) {

        long orderCount =
                orderRepository.countByUserId(user.getId());

        return AdminUserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .joined(user.getCreatedAt())
                .orders(orderCount)
                .status(
                        Boolean.TRUE.equals(user.getActive())
                                ? "Active"
                                : "Blocked"
                )
                .build();
    }
}