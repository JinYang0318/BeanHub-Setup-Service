package com.beanhub.setup_service.mock.mockRequest;

import com.beanhub.setup_service.mock.mockDto.MockProductCategoryDTO;
import com.beanhub.setup_service.model.request.ProductCategoryRequest;

public class MockProductCategoryRequest {
    public static ProductCategoryRequest getProductCategoryRequest(){
        return ProductCategoryRequest.builder()
                .productCategoryDTO(MockProductCategoryDTO.getMockProductCategoryDTO())
                .build();
    }
}
