package com.beanhub.setup_service.mapperTest;

import com.beanhub.setup_service.mapper.ProductCategoryMapper;
import com.beanhub.setup_service.mapper.ProductCategoryMapperImpl;
import com.beanhub.setup_service.mock.mockDto.MockBaseAuditDTO;
import com.beanhub.setup_service.mock.mockDto.MockProductCategoryDTO;
import com.beanhub.setup_service.mock.mockEntity.MockBaseAudit;
import com.beanhub.setup_service.mock.mockEntity.MockProductCategory;
import com.beanhub.setup_service.mock.mockResponse.MockProductCategoryResponse;
import com.beanhub.setup_service.model.dto.BaseAuditDTO;
import com.beanhub.setup_service.model.dto.ProductCategoryDTO;
import com.beanhub.setup_service.model.entity.ProductCategory;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {ProductCategoryMapperImpl.class})
public class ProductCategoryMapperTest {
    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Test
    @DisplayName("Given: productCategory, When: mapToDTO, Then: return productCategoryDto")
    void mapToDto() {
        ProductCategory productCategory = MockProductCategory.getProductCategory();
        ProductCategoryDTO productCategoryDTO = MockProductCategoryDTO.getMockProductCategoryDTO();

        assertThat(productCategoryMapper.mapToDTO(productCategory)).isEqualTo(productCategoryDTO);
    }

    @Test
    @DisplayName("Given: baseAuditDTO, When: mapToBaseAuditDTO, Then: return productCategory")
    void mapToBaseAuditDTO() {
        ProductCategory productCategory = MockProductCategory.getProductCategory();
        BaseAuditDTO expected = MockBaseAuditDTO.getBaseAuditDTO();

        BaseAuditDTO actual = productCategoryMapper.mapToBaseAuditDTO(productCategory);

        assertThat(actual.createdDate()).isEqualTo(expected.createdDate());

        assertThat(actual.createdDate().toLocalDateTime())
                .isEqualTo(expected.createdDate().toLocalDateTime());
    }

    @Test
    @DisplayName("Given: productCategoryResponse, When: mapToResponse, Then: return productCategory")
    void mapToResponse() {
        ProductCategory productCategory = MockProductCategory.getProductCategory();
        ProductCategoryResponse productCategoryResponse = MockProductCategoryResponse.getProductCategoryResponse();

        assertThat(productCategoryMapper.mapToResponse(productCategory)).isEqualTo(productCategoryResponse);
    }

    @Test
    @DisplayName("Given: null, When: mapToDTO, Then: return null")
    void mapToDTOIsNull() {
        assertThat(productCategoryMapper.mapToDTO(null)).isNull();
    }

    @Test
    @DisplayName("Given: null, When: mapToBaseAuditDTO, Then: return null")
    void mapToBaseAuditDTOIsNull() {
        assertThat(productCategoryMapper.mapToBaseAuditDTO(null)).isNull();
    }

    @Test
    @DisplayName("Given: null, When: mapToResponse, Then: return null")
    void mapToResponseIsNull() {
        assertThat(productCategoryMapper.mapToResponse(null)).isNull();
    }
}
