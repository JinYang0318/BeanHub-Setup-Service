package com.beanhub.setup_service.mock.mockEntity;

import com.beanhub.setup_service.model.entity.ProductCategory;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public class MockProductCategory {
    public static ProductCategory getProductCategory(){
        return ProductCategory.builder()
                .productCategoryId(1L)
                .productCategoryName("Tea")
                .productCategoryDescription("Various tea beverages")
                .createdBy("admin")
                .createdDate(
                        OffsetDateTime.parse("2026-03-14T13:56:05.14732+08:00")
                                .toLocalDateTime()
                )
                .updatedBy(null)
                .updatedDate(null)
                .build();
    }
}
