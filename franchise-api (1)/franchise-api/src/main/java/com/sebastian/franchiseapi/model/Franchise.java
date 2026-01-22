package com.sebastian.franchiseapi.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// Getters, Setters and Constructors
@Data
@NoArgsConstructor
@AllArgsConstructor


@Document(collection = "franchises")

public class Franchise {

    @Id
    private String id;

    private String name;
}


