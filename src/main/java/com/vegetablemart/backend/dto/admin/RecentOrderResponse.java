package com.vegetablemart.backend.dto.admin;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecentOrderResponse {

    private Long orderId;
    private String customer;
    private BigDecimal amount;
    private String status;
}