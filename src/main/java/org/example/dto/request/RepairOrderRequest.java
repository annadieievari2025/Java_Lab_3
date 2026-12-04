package org.example.dto.request;

import jakarta.validation.constraints.NotBlank;

public record RepairOrderRequest(
        @NotBlank String carVin
) {}