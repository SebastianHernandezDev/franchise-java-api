package com.sebastian.franchiseapi.service;

import com.sebastian.franchiseapi.exception.ResourceNotFoundException;
import com.sebastian.franchiseapi.model.Product;
import com.sebastian.franchiseapi.model.ProductWithBranchDTO;
import com.sebastian.franchiseapi.repository.BranchRepository;
import com.sebastian.franchiseapi.repository.FranchiseRepository;
import com.sebastian.franchiseapi.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

        private final ProductRepository productRepository;
        private final BranchRepository branchRepository;
        private final FranchiseRepository franchiseRepository;

    // Crear producto
    public Mono<Product> createProduct(Product product) {
                // Ensure branch exists before creating product
                return branchRepository.findById(product.getBranchId())
                                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Branch not found")))
                                .flatMap(b -> productRepository.save(product));
    }

    // Obtener producto por id
    public Mono<Product> getProduct(String id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Product not found")
                ));
    }

    // Obtener productos por sucursal
    public Flux<Product> getProductsByBranch(String branchId) {
                // Verify branch exists then return products
                return branchRepository.findById(branchId)
                                .flatMapMany(b -> productRepository.findByBranchId(branchId))
                                .switchIfEmpty(Flux.error(new ResourceNotFoundException("Branch not found")));
    }

    // Producto con mayor stock por sucursal (orden en BD)
    public Mono<Product> getTopProductByBranch(String branchId) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Branch not found")))
                .flatMap(b -> productRepository.findByBranchIdOrderByStockDesc(branchId)
                        .next()
                        .switchIfEmpty(Mono.error(new ResourceNotFoundException("No products found for branch"))));
    }

    // Eliminar producto
    public Mono<Boolean> deleteProduct(String id) {
        return productRepository.findById(id)
                .flatMap(product ->
                        productRepository.delete(product).thenReturn(true)
                )
                .defaultIfEmpty(false);
    }


    // Actualizar stock
    public Mono<Product> updateProductStock(String productId, int newStock) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Product not found")
                ))
                .map(product -> {
                    product.setStock(newStock);
                    return product;
                })
                .flatMap(productRepository::save);
    }

    // Actualizar nombre
    public Mono<Product> updateProductName(String productId, String newName) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Product not found")
                ))
                .map(product -> {
                    product.setName(newName);
                    return product;
                })
                .flatMap(productRepository::save);
    }

    // Productos con mayor stock por sucursal para una franquicia
    public Flux<ProductWithBranchDTO> getTopProductsByBranchForFranchise(String franchiseId) {
        // Verify franchise exists first
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franchise not found")))
                .flatMapMany(f -> branchRepository.findByFranchiseId(franchiseId))
                .flatMap(branch ->
                        productRepository.findByBranchIdOrderByStockDesc(branch.getId())
                                .next()
                                .map(product -> new ProductWithBranchDTO(
                                        product.getId(),
                                        product.getName(),
                                        product.getStock(),
                                        branch.getId(),
                                        branch.getName()
                                ))
                );
    }

        public Flux<Product> getAllProducts() {
                return productRepository.findAll();
        }
}
