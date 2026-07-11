package com.beanhub.setup_service.service;

import com.beanhub.setup_service.exception.NotFoundException;
import com.beanhub.setup_service.mapper.ProductCategoryMapper;
import com.beanhub.setup_service.mock.mockEntity.MockProductCategory;
import com.beanhub.setup_service.mock.mockResponse.MockProductCategoryResponse;
import com.beanhub.setup_service.model.entity.ProductCategory;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import com.beanhub.setup_service.repository.ProductCategoryRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
@ExtendWith(SpringExtension.class)
class ProductCategoryServiceTest {
    @Autowired
    private ProductCategoryService productCategoryService;

    @MockitoBean
    private ProductCategoryRepository productCategoryRepository;

    @MockitoSpyBean
    private ProductCategoryMapper productCategoryMapper;

    @Test
    @DisplayName("Given: product category sequence found, When: findProductCategoryByProductCategoryId, Then: return ProductCategoryResponse")
    void findProductCategoryByProductCategoryId() throws NotFoundException {
        ProductCategoryResponse productCategoryResponse = MockProductCategoryResponse.getProductCategoryResponse();
        when(productCategoryRepository.findById(anyLong()))
                .thenReturn(Optional.of(MockProductCategory.getProductCategory()));

        ProductCategoryResponse resultProductCategoryResponse = productCategoryService.findProductCategoryByProductCategoryId(1L);

        verify(productCategoryRepository).findById(1L);
        verify(productCategoryMapper).mapToResponse(any(ProductCategory.class));
        assertThat(resultProductCategoryResponse).isEqualTo(productCategoryResponse);
    }

    @Test
    @DisplayName("Given: product category id not found, When: findProductCategoryByProductCategoryId, Then: throw NotFoundException")
    void findProductCategoryByProductCategoryIdNotFound() {
        when(productCategoryRepository.findById(anyLong()))
                .thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> productCategoryService.findProductCategoryByProductCategoryId(999L)
        );

        verify(productCategoryRepository).findById(999L);
        verify(productCategoryMapper, never()).mapToDTO(any(ProductCategory.class));

        assertThat(exception.getMessage())
                .isEqualTo("Product category not found with id [999]");
    }
}