package com.example.customerservice.dto;

import com.example.customerservice.model.CaseStatus;
import com.example.customerservice.model.Priority;
import jakarta.validation.constraints.NotBlank;
import java.time.Instant;

public class CaseDtos {
    public record Create(
            @NotBlank String title,
            @NotBlank String description,
            Priority priority   // optional; default MEDIUM if null
    ) {}

    public record Update(
            @NotBlank String title,
            @NotBlank String description,
            Priority priority
    ) {}

    public record StatusPatch(
            CaseStatus status
    ) {}

    public record Response(
            Long id, String title, String description, CaseStatus status, Priority priority,
            Instant createdAt, Instant updatedAt, Long customerId
    ) {}
}
