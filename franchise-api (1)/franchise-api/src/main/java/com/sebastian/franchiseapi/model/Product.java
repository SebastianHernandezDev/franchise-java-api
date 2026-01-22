package com.sebastian.franchiseapi.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor


@Document(collection = "products")
public class Product {

    @Id
    private String id;

    private String name;
    private int stock;
    private String branchId; // Relación con Branch
}
