package com.sebastian.franchiseapi.service;

import com.sebastian.franchiseapi.exception.ResourceNotFoundException;
import com.sebastian.franchiseapi.model.Franchise;
import com.sebastian.franchiseapi.repository.FranchiseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class FranchiseServiceTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private FranchiseService franchiseService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateFranchise() {
        Franchise franchise = new Franchise("1", "McDonalds");

        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(Mono.just(franchise));

        StepVerifier.create(franchiseService.createFranchise(franchise))
                .expectNextMatches(f ->
                        f.getId().equals("1") &&
                                f.getName().equals("McDonalds")
                )
                .verifyComplete();
    }

    @Test
    void testUpdateFranchiseName() {
        Franchise existing = new Franchise("1", "Old Name");
        Franchise updated = new Franchise("1", "New Name");

        when(franchiseRepository.findById("1"))
                .thenReturn(Mono.just(existing));

        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(Mono.just(updated));

        StepVerifier.create(franchiseService.updateFranchiseName("1", "New Name"))
                .expectNextMatches(f ->
                        f.getId().equals("1") &&
                                f.getName().equals("New Name")
                )
                .verifyComplete();
    }

    @Test
    void testUpdateFranchiseName_NotFound() {
        when(franchiseRepository.findById("99"))
                .thenReturn(Mono.empty());

        StepVerifier.create(franchiseService.updateFranchiseName("99", "Does Not Matter"))
                .expectError(ResourceNotFoundException.class)
                .verify();
    }
}
