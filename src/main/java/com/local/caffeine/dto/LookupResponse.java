package com.local.caffeine.dto;

import lombok.Builder;

@Builder
public record LookupResponse(
    Long id,
    String name,
    String code
) {
}
