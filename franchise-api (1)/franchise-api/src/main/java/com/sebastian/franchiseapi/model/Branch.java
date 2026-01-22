package com.sebastian.franchiseapi.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Document(collection = "branches")
public class Branch {

    @Id
    private String id;

    private String name;

    private String franchiseId; // Relación con Franchise
}
