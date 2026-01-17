package com.shervin.pss.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.shervin.pss.entity.Inventory;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
}
