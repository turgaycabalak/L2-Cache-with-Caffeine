package com.local.caffeine.dto;

import java.time.LocalDateTime;

import lombok.Builder;

@Builder
public record EmailResponse(
    Long id,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    String emailAddress,
    String description
) {
}
