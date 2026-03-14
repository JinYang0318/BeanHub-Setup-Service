package com.beanhub.setup_service.constant;

public class EndPointConstant {
    private EndPointConstant() {
        throw new IllegalStateException("EndPoint Constant Class");
    }

    //Setting Base Url
    public static final String SETUP_BASE_URL = "/api/beanhub/setup";


    //Variable
    public static final String PRODUCT_CATEGORY_ID = "/{productCategoryId}";

    //Unit
    private static final String PRODUCT_CATEGORY = "/productCategory";

    //Country Endpoint
    public static final String FIND_PRODUCT_CATEGORY = SETUP_BASE_URL + PRODUCT_CATEGORY;
    public static final String FIND_PRODUCT_CATEGORY_BY_PRODUCT_CATEGORY_ID = SETUP_BASE_URL + PRODUCT_CATEGORY + PRODUCT_CATEGORY_ID;
    public static final String UPDATE_PRODUCT_CATEGORY_BY_PRODUCT_CATEGORY_ID = SETUP_BASE_URL + PRODUCT_CATEGORY + PRODUCT_CATEGORY_ID;
    public static final String DELETE_PRODUCT_CATEGORY_BY_PRODUCT_CATEGORY_ID = SETUP_BASE_URL + PRODUCT_CATEGORY + PRODUCT_CATEGORY_ID;
}