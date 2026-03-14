package com.beanhub.setup_service.model.dto;

import lombok.Builder;

@Builder
public record ProductCategoryDTO(
        String productCategoryName,
        String productCategoryDescription,
        String test
) {
}