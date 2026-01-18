package com.shervin.pss.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "inventory")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private int productId;

    private String itemName;

    private int stock;

    @Column(precision = 15, scale = 2)
    private BigDecimal totalPrice;

    private String uom;
}

