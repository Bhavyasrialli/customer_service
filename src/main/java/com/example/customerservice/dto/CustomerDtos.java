package com.example.customerservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

public class CustomerDtos {
    public record CreateOrUpdate(
            @NotBlank String firstName,
            @NotBlank String lastName,
            @Email @NotBlank String email,
            String phoneNumber
    ) {}
    public record Response(
            Long id, String firstName, String lastName, String email, String phoneNumber, Instant createdAt
    ) {}
}
