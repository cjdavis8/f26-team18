package com.example.petpal.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PetRegistrationRequest (
    @NotNull Long customerId,
    @NotBlank @Size(max = 100) String name,
    @NotBlank @Size(max = 100) String breed,
    @Min(0) @Max(25) int age,
    @Min(1) @Max(500) int weight
) {
    
}