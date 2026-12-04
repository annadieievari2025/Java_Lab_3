package org.example.dto.request;

import jakarta.validation.constraints.NotBlank;

public record MechanicRequest(
        @NotBlank String name,
        String phone,
        @NotBlank String specialization
) {}