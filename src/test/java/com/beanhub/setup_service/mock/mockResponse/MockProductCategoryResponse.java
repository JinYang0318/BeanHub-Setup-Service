package com.beanhub.setup_service.mock.mockResponse;

import com.beanhub.setup_service.mock.mockDto.MockBaseAuditDTO;
import com.beanhub.setup_service.mock.mockDto.MockProductCategoryDTO;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;

public class MockProductCategoryResponse {
    public static ProductCategoryResponse getProductCategoryResponse() {
        return ProductCategoryResponse.builder()
                .productCategoryId(1L)
                .productCategoryDTO(MockProductCategoryDTO.getMockProductCategoryDTO())
                .baseAuditDTO(MockBaseAuditDTO.getBaseAuditDTO())
                .build();
    }
}
