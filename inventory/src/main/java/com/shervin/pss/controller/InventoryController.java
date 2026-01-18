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

    @PostMapping("/seed")
    public ResponseEntity<String> seedInventory(@RequestBody List<Inventory> items) {
        inventoryRepository.saveAll(items);
        return ResponseEntity.ok("Inventory seeded successfully");
    }

    @GetMapping
    public ResponseEntity<List<Inventory>> getAll() {
        return ResponseEntity.ok(inventoryRepository.findAll());
    }
}
