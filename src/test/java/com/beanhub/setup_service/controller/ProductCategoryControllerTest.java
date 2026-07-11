package com.beanhub.setup_service.controller;

import com.beanhub.setup_service.constant.ErrorCode;
import com.beanhub.setup_service.exception.NotFoundException;
import com.beanhub.setup_service.mock.mockEntity.MockProductCategory;
import com.beanhub.setup_service.mock.mockResponse.MockProductCategoryResponse;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import com.beanhub.setup_service.service.ProductCategoryService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductCategoryController.class)
class ProductCategoryControllerTest {
    private final static String TEST_URL = "/api/beanhub/setup/productCategory";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductCategoryService productCategoryService;

    @Test
    @DisplayName("Given: product category id found, When: GET /api/beanhub/setup/productCategory/1, Then: return 200 status with Product Category response")
    void findProductCategoryById() throws Exception {
        ProductCategoryResponse productCategoryResponse = MockProductCategoryResponse.getProductCategoryResponse();

        when(productCategoryService.findProductCategoryByProductCategoryId(anyLong())).thenReturn(productCategoryResponse);


        mockMvc.perform(get(TEST_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productCategoryDTO.productCategoryName")
                        .value(productCategoryResponse.getProductCategoryDTO().productCategoryName()))
                .andExpect(jsonPath("$.productCategoryDTO.productCategoryDescription")
                        .value(productCategoryResponse.getProductCategoryDTO().productCategoryDescription()))
                .andExpect(jsonPath("$.baseAuditDTO.createdBy")
                        .value(productCategoryResponse.getBaseAuditDTO().createdBy()));


        verify(productCategoryService).findProductCategoryByProductCategoryId(1L);
    }

    @Test
    @DisplayName("Given: country sequence not found, When: GET /api/beanhub/setup/productCategory/999, Then: return 404 status with Error Message")
    void findProductCategoryByIdNotFound() throws Exception {
        when(productCategoryService.findProductCategoryByProductCategoryId(9999L))
                .thenThrow(new NotFoundException(ErrorCode.PRODUCT_CATEGORY_NOT_FOUND_WITH_ID.format(9999L)));

        mockMvc.perform(get(TEST_URL + "/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Product category not found with id [9999]"));


        verify(productCategoryService).findProductCategoryByProductCategoryId(9999L);
    }

    @Test
    @DisplayName("Given: invalid country sequence, When: /api/beanhub/setup/productCategory/1a, Then: 400 status with Bad Request")
    void findProductCategoryByIdBadRequest() throws Exception {
        mockMvc.perform(get(TEST_URL + "/1a"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Failed to convert 'productCategoryId' with value: '1a'"));
        verifyNoInteractions(productCategoryService);
    }
}