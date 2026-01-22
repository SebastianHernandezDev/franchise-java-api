package com.sebastian.franchiseapi.repository;

import com.sebastian.franchiseapi.model.Branch;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface BranchRepository extends ReactiveMongoRepository<Branch, String> {

    // Todas las sucursales de una franquicia
    Flux<Branch> findByFranchiseId(String franchiseId);
}
