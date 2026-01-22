package com.sebastian.franchiseapi.repository;

import com.sebastian.franchiseapi.model.Franchise;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FranchiseRepository
        extends ReactiveMongoRepository<Franchise, String> {
}
