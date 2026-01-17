package com.shervin.pss.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.shervin.pss.entity.Inventory;
import com.shervin.pss.repository.InventoryRepository;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryRepository inventoryRepository;

    /**
     * Seed or update inventory items.
     * Accepts a JSON array of inventory items.
     */
    @PostMapping("/seed")
    public ResponseEntity<String> seedInventory(@RequestBody List<Inventory> items) {
        inventoryRepository.saveAll(items);
        return ResponseEntity.ok("Inventory seeded/updated successfully!");
    }

    /**
     * Get all inventory items.
     */
    @GetMapping("/all")
    public ResponseEntity<List<Inventory>> getAllInventory() {
        return ResponseEntity.ok(inventoryRepository.findAll());
    }
}
