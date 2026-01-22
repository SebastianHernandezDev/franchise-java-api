package com.sebastian.franchiseapi.controller;

import com.sebastian.franchiseapi.model.Product;
import com.sebastian.franchiseapi.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public Flux<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Crear producto
    @PostMapping
    public Mono<ResponseEntity<Product>> createProduct(@RequestBody Product product) {
        return productService.createProduct(product)
                .map(created -> ResponseEntity.status(HttpStatus.CREATED).body(created));
    }

    //Obtener producto por id
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Product>> getProduct(@PathVariable String id) {
        return productService.getProduct(id)
                .map(ResponseEntity::ok);
    }

    //Obtener productos por sucursal
    @GetMapping("/branch/{branchId}")
    public Flux<Product> getProductsByBranch(@PathVariable String branchId) {
        return productService.getProductsByBranch(branchId);
    }

    //Producto con mayor stock por sucursal
    @GetMapping("/branch/{branchId}/top")
    public Mono<ResponseEntity<Product>> getTopProductByBranch(@PathVariable String branchId) {
        return productService.getTopProductByBranch(branchId)
                .map(ResponseEntity::ok);
    }

    //Eliminar producto
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteProduct(@PathVariable String id) {
        return productService.deleteProduct(id)
                .map(deleted -> {
                    if (deleted) {
                        return ResponseEntity.noContent().build();
                    }
                    return ResponseEntity.notFound().build();
                });
    }


    // 6. Actualizar stock
    @PutMapping("/{id}/stock")
    public Mono<ResponseEntity<Product>> updateProductStock(
            @PathVariable String id,
            @RequestParam int stock) {

        return productService.updateProductStock(id, stock)
                .map(ResponseEntity::ok);
    }

    // 7. Actualizar nombre
    @PutMapping("/{id}/name")
    public Mono<ResponseEntity<Product>> updateProductName(
            @PathVariable String id,
            @RequestParam String name) {

        return productService.updateProductName(id, name)
                .map(ResponseEntity::ok);
    }
}
