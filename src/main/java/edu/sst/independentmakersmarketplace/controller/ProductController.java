package edu.sst.independentmakersmarketplace.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST endpoints for product listings.
 *
 * <p>Routes, HTTP verbs, and method names follow the Lab 02 specification.
 * Service and DTO layers are not part of this phase, so handlers are
 * route-complete placeholders returning 501 until they are wired up.</p>
 */
@RestController
@RequestMapping("/api/listings")
public class ProductController {

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody Object request) {
        return notImplemented();
    }

    @GetMapping
    public ResponseEntity<Void> findAll() {
        return notImplemented();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Void> findById(@PathVariable Long id) {
        return notImplemented();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> replace(@PathVariable Long id, @RequestBody Object request) {
        return notImplemented();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> patch(@PathVariable Long id, @RequestBody Object request) {
        return notImplemented();
    }

    @GetMapping("/search")
    public ResponseEntity<Void> searchByTag(@RequestParam("tag") String tag) {
        return notImplemented();
    }

    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<Void> findByOwnerId(@PathVariable Long ownerId) {
        return notImplemented();
    }

    private ResponseEntity<Void> notImplemented() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}
