package com.sebastian.franchiseapi.service;

import com.sebastian.franchiseapi.exception.ResourceNotFoundException;
import com.sebastian.franchiseapi.model.Branch;
import com.sebastian.franchiseapi.repository.BranchRepository;
import com.sebastian.franchiseapi.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Mono<Branch> createBranch(Branch branch) {
        // Ensure the franchise exists before creating a branch
        return franchiseRepository.findById(branch.getFranchiseId())
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franchise not found")))
                .flatMap(fr -> branchRepository.save(branch));
    }

    public Flux<Branch> getAllBranches() {
        return branchRepository.findAll();
    }

    public Mono<Branch> getBranch(String id) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Branch not found")));
    }

    public Mono<Branch> updateBranchName(String branchId, String newName) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Branch not found")
                ))
                .map(branch -> {
                    branch.setName(newName);
                    return branch;
                })
                .flatMap(branchRepository::save);
    }
}
