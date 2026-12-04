package org.example.mapper;

import org.example.RepairOrder;
import org.example.dto.response.RepairOrderResponse;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RepairOrderMapper {

    private final CarMapper carMapper;
    private final JobMapper jobMapper;

    public RepairOrderMapper(CarMapper carMapper, JobMapper jobMapper) {
        this.carMapper = carMapper;
        this.jobMapper = jobMapper;
    }

    public RepairOrderResponse toResponse(RepairOrder order) {
        return new RepairOrderResponse(
                order.getId(),
                carMapper.toResponse(order.getCar()),
                order.getJobs().stream()
                        .map(jobMapper::toResponse)
                        .collect(Collectors.toList()),
                order.getStatus(),
                order.getFinalCost(),
                order.getCompletedAt()
        );
    }
}