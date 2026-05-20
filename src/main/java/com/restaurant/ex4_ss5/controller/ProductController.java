package com.restaurant.ex4_ss5.controller;

import com.restaurant.ex4_ss5.entity.Product;
import com.restaurant.ex4_ss5.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // GET ALL
    @GetMapping
    public ResponseEntity<?> getAll() {

        return ResponseEntity.ok(service.getAll());
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {

        try {
            return ResponseEntity.ok(service.getById(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // POST
    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody Product product
    ) {

        Product saved = service.create(product);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    // PUT
    @PutMapping("/{id}")
    public ResponseEntity<?> updateFull(
            @PathVariable Long id,
            @Valid @RequestBody Product product
    ) {

        try {
            Product updated = service.updateFull(id, product);

            return ResponseEntity.ok(updated);

        } catch (Exception e) {

            return ResponseEntity.notFound().build();
        }
    }

    // PATCH
    @PatchMapping("/{id}")
    public ResponseEntity<?> updatePartial(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates
    ) {

        try {

            Product updated =
                    service.updatePartial(id, updates);

            return ResponseEntity.ok(updated);

        } catch (Exception e) {

            return ResponseEntity.notFound().build();
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        try {

            service.delete(id);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {

            return ResponseEntity.notFound().build();
        }
    }
}