package com.beanhub.setup_service.constant;

import lombok.Getter;

@Getter
public enum ErrorCode {

    PRODUCT_CATEGORY_NOT_FOUND_WITH_ID("Product category not found with id [%s]");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String format(Object... args) {
        return String.format(message, args);
    }
}