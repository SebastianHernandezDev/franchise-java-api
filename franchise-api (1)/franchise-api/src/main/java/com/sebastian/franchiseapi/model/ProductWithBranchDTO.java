package com.sebastian.franchiseapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ProductWithBranchDTO {
    private String productId;
    private String productName;
    private int stock;
    private String branchId;
    private String branchName;
}


