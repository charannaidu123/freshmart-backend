package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.admin.AdminDashboardResponse;
import com.vegetablemart.backend.dto.admin.RecentOrderResponse;
import com.vegetablemart.backend.entity.Order;
import com.vegetablemart.backend.entity.OrderStatus;
import com.vegetablemart.backend.repository.OrderRepository;
import com.vegetablemart.backend.repository.UserRepository;
import com.vegetablemart.backend.repository.VegetableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final VegetableRepository vegetableRepository;
    private final OrderRepository orderRepository;

    @Override
    public AdminDashboardResponse getDashboardData() {

        // Total users
        long totalUsers = userRepository.count();

        // Total active products
        long totalProducts = vegetableRepository.countByActiveTrue();

        // Total orders
        long totalOrders = orderRepository.count();

        // Active users
        long activeUsers = userRepository.countByActiveTrue();

        // Low stock products
        // Products having quantity less than 10
        long lowStockProducts =
                vegetableRepository.countByQuantityLessThan(
                        BigDecimal.valueOf(10)
                );

        // Delivered orders
        long deliveredOrders =
                orderRepository.countByStatus(OrderStatus.DELIVERED);

        // Pending orders
        long pendingOrders =
                orderRepository.countByStatus(OrderStatus.PLACED)
                        + orderRepository.countByStatus(OrderStatus.CONFIRMED)
                        + orderRepository.countByStatus(OrderStatus.PACKED)
                        + orderRepository.countByStatus(OrderStatus.OUT_FOR_DELIVERY);

        // Revenue
        BigDecimal totalRevenue = orderRepository.findAll()
                .stream()
                .filter(order -> order.getStatus() != OrderStatus.CANCELLED)
                .map(Order::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Recent 5 orders
        List<RecentOrderResponse> recentOrders =
                orderRepository.findTop5ByOrderByOrderDateDesc()
                        .stream()
                        .map(this::mapToRecentOrder)
                        .toList();

        return AdminDashboardResponse.builder()
                .totalUsers(totalUsers)
                .totalProducts(totalProducts)
                .totalOrders(totalOrders)
                .totalRevenue(totalRevenue)
                .pendingOrders(pendingOrders)
                .deliveredOrders(deliveredOrders)
                .lowStockProducts(lowStockProducts)
                .activeUsers(activeUsers)
                .recentOrders(recentOrders)
                .build();
    }

    private RecentOrderResponse mapToRecentOrder(Order order) {

        return RecentOrderResponse.builder()
                .orderId(order.getId())
                .customer(order.getUser().getName())
                .amount(order.getTotalAmount())
                .status(formatStatus(order.getStatus()))
                .build();
    }

    private String formatStatus(OrderStatus status) {

        return switch (status) {

            case PLACED ->
                    "Placed";

            case CONFIRMED ->
                    "Confirmed";

            case PACKED ->
                    "Packed";

            case OUT_FOR_DELIVERY ->
                    "Out for Delivery";

            case DELIVERED ->
                    "Delivered";

            case CANCELLED ->
                    "Cancelled";
        };
    }
}