package com.beanhub.setup_service.controller;

import com.beanhub.setup_service.constant.EndPointConstant;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import com.beanhub.setup_service.service.ProductCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ProductCategoryController {
    private final ProductCategoryService productCategoryService;

    @GetMapping(EndPointConstant.FIND_PRODUCT_CATEGORY_BY_PRODUCT_CATEGORY_ID)
    public ResponseEntity<ProductCategoryResponse> findProductCategoryById(@PathVariable Long productCategoryId) {
        return ResponseEntity.ok().body(productCategoryService.findProductCategoryByProductCategoryId(productCategoryId));
    }
    
    public String value = null;
}