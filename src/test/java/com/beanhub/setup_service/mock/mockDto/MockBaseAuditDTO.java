package com.beanhub.setup_service.mock.mockDto;

import com.beanhub.setup_service.model.dto.BaseAuditDTO;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public class MockBaseAuditDTO {
    public static BaseAuditDTO getBaseAuditDTO() {
        return BaseAuditDTO.builder()
                .createdBy("admin")
                .createdDate(
                        OffsetDateTime.parse("2026-03-14T13:56:05.14732+08:00")
                )
                .updatedBy(null)
                .updatedDate(null)
                .build();
    }
}
