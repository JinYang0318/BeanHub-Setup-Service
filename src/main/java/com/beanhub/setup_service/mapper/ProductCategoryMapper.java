package com.beanhub.setup_service.mapper;

import com.beanhub.setup_service.model.dto.BaseAuditDTO;
import com.beanhub.setup_service.model.dto.ProductCategoryDTO;
import com.beanhub.setup_service.model.entity.ProductCategory;
import com.beanhub.setup_service.model.response.ProductCategoryResponse;
import com.beanhub.setup_service.util.DateTimeUtil;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = DateTimeUtil.class)
public interface ProductCategoryMapper {

    @Mapping(target = "productCategoryName", source = "productCategoryName")
    @Mapping(target = "productCategoryDescription", source = "productCategoryDescription")
    ProductCategoryDTO mapToDTO(ProductCategory productCategory);

    @Mapping(target = "createdDate", source = "createdDate")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "updatedDate", source = "updatedDate")
    @Mapping(target = "updatedBy", source = "updatedBy")
    BaseAuditDTO mapToBaseAuditDTO(ProductCategory productCategory);


    @Mapping(target = "productCategoryId", source = "productCategoryId")
    @Mapping(target = "productCategoryDTO", source = "productCategory")
    @Mapping(target = "baseAuditDTO", source = "productCategory")
    ProductCategoryResponse mapToResponse(ProductCategory productCategory);

}