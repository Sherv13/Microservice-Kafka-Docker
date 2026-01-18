package com.shervin.pss.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

import com.shervin.pss.entity.Inventory;
import com.shervin.pss.repository.InventoryRepository;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    @Transactional
    public void reduceStock(
            int productId,
            String itemName,
            int quantity,
            BigDecimal unitPrice,
            String uom
    ) {

        Inventory inv = inventoryRepository.findByProductId(productId)
                .orElse(
                        Inventory.builder()
                                .productId(productId)
                                .itemName(itemName)
                                .stock(0)
                                .totalPrice(BigDecimal.ZERO)
                                .uom(uom)
                                .build()
                );

        int newStock = inv.getStock() - quantity;

        inv.setStock(newStock);

        BigDecimal newTotalPrice =
                unitPrice.multiply(BigDecimal.valueOf(newStock));

        inv.setTotalPrice(newTotalPrice);

        inventoryRepository.save(inv);
    }
}


