package com.sebastian.franchiseapi.repository;

import com.sebastian.franchiseapi.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Flux;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {

    // Obtener todos los productos de una sucursal
    Flux<Product> findByBranchId(String branchId);

    // Obtener productos ordenados por stock descendente
    Flux<Product> findByBranchIdOrderByStockDesc(String branchId);
}
