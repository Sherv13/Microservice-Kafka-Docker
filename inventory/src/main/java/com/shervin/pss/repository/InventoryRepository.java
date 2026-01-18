package com.shervin.pss.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shervin.pss.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    Optional<Inventory> findByProductId(int productId);
}
