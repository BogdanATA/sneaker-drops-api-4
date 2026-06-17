package com.pluralsight.sneakerdrops.controllers;


import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.services.SneakerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
@CrossOrigin
public class SneakerController {

    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    public List<Sneaker> search(
            @RequestParam(required = false) String model,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String brand) {
        return sneakerService.search(model, minPrice, maxPrice, year, brand);
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable long id) {
        return sneakerService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Sneaker> create(@Valid @RequestBody Sneaker sneaker) {
        Sneaker saved = sneakerService.createSneaker(sneaker);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public Sneaker update(@PathVariable long id, @Valid @RequestBody Sneaker sneaker) {
        return sneakerService.updateGame(id, sneaker);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        sneakerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
