package com.beanhub.setup_service.model.dto;

import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record BaseAuditDTO(
        OffsetDateTime createdDate,
        String createdBy,
        OffsetDateTime updatedDate,
        String updatedBy
) {}