package com.xpansiv.virogenerator.controller;

import com.xpansiv.virogenerator.model.Generator;
import com.xpansiv.virogenerator.service.GeneratorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/generators")
@Slf4j
public class GeneratorController {

    private final GeneratorService generatorService;

    @Autowired
    public GeneratorController(GeneratorService generatorService) {
        this.generatorService = generatorService;
    }

    /**
     * Sync generators from Xpansiv API
     * POST /api/generators/sync
     */
    @PostMapping("/sync")
    public ResponseEntity<Map<String, Object>> syncGenerators() {
        log.info("Received request to sync generators from Xpansiv API");
        try {
            List<Generator> generators = generatorService.syncGeneratorsFromApi();
            return ResponseEntity.ok(Map.of(
                    "message", "Successfully synced generators",
                    "count", generators.size(),
                    "generators", generators
            ));
        } catch (Exception e) {
            log.error("Error syncing generators: {}", e.getMessage(), e);
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Failed to sync generators",
                            "message", e.getMessage()
                    ));
        }
    }

    /**
     * Get all generators
     * GET /api/generators
     */
    @GetMapping
    public ResponseEntity<List<Generator>> getAllGenerators() {
        log.info("Received request to get all generators");
        List<Generator> generators = generatorService.getAllGenerators();
        return ResponseEntity.ok(generators);
    }

    /**
     * Get generator by ID
     * GET /api/generators/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Generator> getGeneratorById(@PathVariable Long id) {
        log.info("Received request to get generator with ID: {}", id);
        return generatorService.getGeneratorById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create a new generator
     * POST /api/generators
     */
    @PostMapping
    public ResponseEntity<Generator> createGenerator(@Valid @RequestBody Generator generator) {
        log.info("Received request to create new generator: {}", generator.getName());
        Generator created = generatorService.createGenerator(generator);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Update an existing generator
     * PUT /api/generators/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Generator> updateGenerator(
            @PathVariable Long id,
            @Valid @RequestBody Generator generatorDetails) {
        log.info("Received request to update generator with ID: {}", id);
        return generatorService.updateGenerator(id, generatorDetails)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Delete a generator
     * DELETE /api/generators/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteGenerator(@PathVariable Long id) {
        log.info("Received request to delete generator with ID: {}", id);
        boolean deleted = generatorService.deleteGenerator(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Generator deleted successfully"));
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Search generators by name
     * GET /api/generators/search?name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Generator>> searchGenerators(@RequestParam String name) {
        log.info("Received request to search generators by name: {}", name);
        List<Generator> generators = generatorService.searchGeneratorsByName(name);
        return ResponseEntity.ok(generators);
    }

    /**
     * Get generators by country
     * GET /api/generators/country/{country}
     */
    @GetMapping("/country/{country}")
    public ResponseEntity<List<Generator>> getGeneratorsByCountry(@PathVariable String country) {
        log.info("Received request to get generators by country: {}", country);
        List<Generator> generators = generatorService.getGeneratorsByCountry(country);
        return ResponseEntity.ok(generators);
    }

    /**
     * Get generators by type
     * GET /api/generators/type/{type}
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Generator>> getGeneratorsByType(@PathVariable String type) {
        log.info("Received request to get generators by type: {}", type);
        List<Generator> generators = generatorService.getGeneratorsByType(type);
        return ResponseEntity.ok(generators);
    }

    /**
     * Get generators by status
     * GET /api/generators/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Generator>> getGeneratorsByStatus(@PathVariable String status) {
        log.info("Received request to get generators by status: {}", status);
        List<Generator> generators = generatorService.getGeneratorsByStatus(status);
        return ResponseEntity.ok(generators);
    }
}
