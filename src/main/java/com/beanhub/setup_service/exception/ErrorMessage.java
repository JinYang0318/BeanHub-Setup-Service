package com.beanhub.setup_service.exception;

import lombok.Builder;

@Builder
public record ErrorMessage(String message) {
}