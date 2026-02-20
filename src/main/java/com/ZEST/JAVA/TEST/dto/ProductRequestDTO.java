package com.ZEST.JAVA.TEST.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public record ProductRequestDTO(){

    private static String productName;
    private static String createdBy;

    public void setCreatedBy(String tester) {

    }

    public void setProductName(String integrationLaptop) {

    }

    public String productName() {
        return "";
    }
}
