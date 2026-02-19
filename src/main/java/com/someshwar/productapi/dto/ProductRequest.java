package com.someshwar.productapi.dto;

import jakarta.validation.constraints.NotBlank;


public class ProductRequest {

    @NotBlank(message = "Product name is required")
    private String productName;
    
    public String getProductName() {
    	return productName;
    }
    
    public void setProductName(String productName) {
    	 this.productName = productName;
    }
}

