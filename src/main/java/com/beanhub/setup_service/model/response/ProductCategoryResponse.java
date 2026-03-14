package com.beanhub.setup_service.model.response;

import com.beanhub.setup_service.model.dto.BaseAuditDTO;
import com.beanhub.setup_service.model.dto.ProductCategoryDTO;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCategoryResponse {
    Long productCategoryId;
    ProductCategoryDTO productCategoryDTO;
    BaseAuditDTO baseAuditDTO;
}