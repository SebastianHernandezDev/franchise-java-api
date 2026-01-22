package com.sebastian.franchiseapi.repository;


import com.sebastian.franchiseapi.model.Branch;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface BranchService extends ReactiveMongoRepository<Branch, String> {

    // Buscar sucursales por id de franquicia
    Flux<Branch> findByFranquiciaId(String franquiciaId);
}
