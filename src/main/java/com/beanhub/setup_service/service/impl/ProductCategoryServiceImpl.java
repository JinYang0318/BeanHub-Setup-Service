package com.beanhub.setup_service.service.impl;

import com.beanhub.setup_service.constant.ErrorCode;
import com.beanhub.setup_service.exception.NotFoundException;
import com.beanhub.setup_service.mapper.ProductCategoryMapper;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import com.beanhub.setup_service.repository.ProductCategoryRepository;
import com.beanhub.setup_service.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements ProductCategoryService {
    private final ProductCategoryRepository productCategoryRepository;
    private final ProductCategoryMapper productCategoryMapper;

    @Override
    public ProductCategoryResponse findProductCategoryByProductCategoryId(Long productCategoryId) throws NotFoundException {
        return productCategoryRepository.findById(productCategoryId)
                .map(productCategoryMapper::mapToResponse)
                .orElseThrow(() -> new NotFoundException(ErrorCode.PRODUCT_CATEGORY_NOT_FOUND_WITH_ID.format(productCategoryId)));
    }
}