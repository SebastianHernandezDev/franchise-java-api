package com.sebastian.franchiseapi.service;

import com.sebastian.franchiseapi.model.Branch;
import com.sebastian.franchiseapi.repository.BranchRepository;
import com.sebastian.franchiseapi.repository.FranchiseRepository;
import com.sebastian.franchiseapi.model.Franchise;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@ExtendWith(MockitoExtension.class)
class BranchServiceTest {

    @Mock
    private BranchRepository branchRepository;

        @Mock
        private FranchiseRepository franchiseRepository;

    @InjectMocks
    private BranchService branchService; 

    @Test
    void testCreateBranch() {
        Branch branch = new Branch("1", "Sucursal Norte", "franchise1");

        Mockito.when(franchiseRepository.findById("franchise1"))
                .thenReturn(Mono.just(new Franchise("franchise1", "Franquicia")));

        Mockito.when(branchRepository.save(branch))
                .thenReturn(Mono.just(branch));

        StepVerifier.create(branchService.createBranch(branch))
                .expectNext(branch)
                .verifyComplete();
    }

    @Test
    void testUpdateBranchName() {
        Branch oldBranch = new Branch("1", "Old Name", "franchise1");
        Branch updatedBranch = new Branch("1", "New Name", "franchise1");

        Mockito.when(branchRepository.findById("1"))
                .thenReturn(Mono.just(oldBranch));

        Mockito.when(branchRepository.save(oldBranch))
                .thenReturn(Mono.just(updatedBranch));

        StepVerifier.create(branchService.updateBranchName("1", "New Name"))
                .expectNext(updatedBranch)
                .verifyComplete();
    }
}
