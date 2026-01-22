package com.sebastian.franchiseapi.controller;

import com.sebastian.franchiseapi.model.Branch;
import com.sebastian.franchiseapi.service.BranchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@RequestMapping("/branches")
public class BranchController {

    private final BranchService branchService;


    @PostMapping
    public Mono<ResponseEntity<Branch>> createBranch(@RequestBody Branch branch) {
        return branchService.createBranch(branch)
                .map(created -> ResponseEntity.status(HttpStatus.CREATED).body(created));
    }

    @GetMapping
    public Flux<Branch> getAllBranches() {
        return branchService.getAllBranches();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Branch>> getBranchById(@PathVariable String id) {
        return branchService.getBranch(id)
                .map(ResponseEntity::ok);
    }


    @PutMapping("/{id}/name")
    public Mono<ResponseEntity<Branch>> updateBranchName(
            @PathVariable String id,
            @RequestParam String name) {

        return branchService.updateBranchName(id, name)
                .map(ResponseEntity::ok);
    }

}
