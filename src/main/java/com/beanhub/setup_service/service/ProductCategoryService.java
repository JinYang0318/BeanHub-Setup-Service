package com.beanhub.setup_service.service;

import com.beanhub.setup_service.exception.NotFoundException;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;

public interface ProductCategoryService {
    ProductCategoryResponse findProductCategoryByProductCategoryId(Long productCategoryId) throws NotFoundException;
}