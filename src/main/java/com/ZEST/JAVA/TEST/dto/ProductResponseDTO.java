package com.ZEST.JAVA.TEST.dto;

import java.time.LocalDateTime;

public record ProductResponseDTO (
            Long id,
            String productName,
            String createdBy,
            LocalDateTime createdOn
    ) {

    public String getProductName() {
        return "";
    }

    public Long getId() {
        return null;
    }

    public String getCreatedBy() {
        return "";
    }
}

