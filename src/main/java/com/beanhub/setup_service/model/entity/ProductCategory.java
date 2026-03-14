package com.beanhub.setup_service.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "PRODUCT_CATEGORY", schema = "SETUP")
@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode(callSuper = true)
@SequenceGenerator(name = "PRODUCT_CATEGORY_ID_GEN", sequenceName = "PRODUCT_CATEGORY_ID_GEN", allocationSize = 1)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductCategory extends BaseAudit {
    @Id
    @GeneratedValue(generator = "PRODUCT_CATEGORY_ID_GEN")
    @Column(name = "PRODUCT_CATEGORY_ID")
    Long productCategoryId;

    @Column(name = "PRODUCT_CATEGORY_NAME")
    String productCategoryName;

    @Column(name = "PRODUCT_CATEGORY_DESCRIPTION")
    String productCategoryDescription;
}