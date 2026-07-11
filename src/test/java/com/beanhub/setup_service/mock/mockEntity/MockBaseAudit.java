package com.beanhub.setup_service.mock.mockEntity;

import com.beanhub.setup_service.model.entity.BaseAudit;

import java.time.LocalDateTime;

public class MockBaseAudit {
    public static BaseAudit getBaseAudit() {
        return BaseAudit.builder()
                .createdBy("admin")
                .createdDate(LocalDateTime.parse("2026-03-14T13:56:05.14732+08:00"))
                .updatedBy(null)
                .updatedDate(null)
                .build();
    }
}
