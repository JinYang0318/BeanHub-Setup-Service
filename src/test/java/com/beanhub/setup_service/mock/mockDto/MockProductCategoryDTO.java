package com.beanhub.setup_service.mock.mockDto;

import com.beanhub.setup_service.model.dto.ProductCategoryDTO;

public class MockProductCategoryDTO {
    public static ProductCategoryDTO getMockProductCategoryDTO(){
        return ProductCategoryDTO.builder()
                .productCategoryName("Tea")
                .productCategoryDescription("Various tea beverages")
                .build();
    }
}
