package com.sebastian.franchiseapi.controller;

import com.sebastian.franchiseapi.model.Franchise;
import com.sebastian.franchiseapi.model.ProductWithBranchDTO;
import com.sebastian.franchiseapi.service.FranchiseService;
import com.sebastian.franchiseapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/franchises")
public class FranchiseController {

    private final FranchiseService franchiseService;
    private final ProductService productService;


    @PostMapping
    public Mono<ResponseEntity<Franchise>> createFranchise(@RequestBody Franchise franchise) {
        return franchiseService.createFranchise(franchise)
                .map(created -> ResponseEntity.status(HttpStatus.CREATED).body(created));
    }

    @GetMapping
    public Flux<Franchise> getAllFranchises() {
        return franchiseService.getAllFranchises();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Franchise>> getFranchiseById(@PathVariable String id) {
        return franchiseService.getFranchise(id)
                .map(ResponseEntity::ok);
    }


    @PutMapping("/{id}/name")
    public Mono<ResponseEntity<Franchise>> updateFranchiseName(
            @PathVariable String id,
            @RequestParam String name) {

        return franchiseService.updateFranchiseName(id, name)
                .map(ResponseEntity::ok);
    }

    // Requisito #7: Productos con mayor stock por sucursal para una franquicia
    @GetMapping("/{id}/top-products-by-branch")
    public Flux<ProductWithBranchDTO> getTopProductsByBranchForFranchise(@PathVariable String id) {
        return productService.getTopProductsByBranchForFranchise(id);
    }
}
