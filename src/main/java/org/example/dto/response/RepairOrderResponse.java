package org.example.dto.response;

import org.example.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record RepairOrderResponse(
        Long id,
        CarResponse car,
        List<JobResponse> jobs,
        OrderStatus status,
        BigDecimal finalCost,
        LocalDateTime completedAt
) {}