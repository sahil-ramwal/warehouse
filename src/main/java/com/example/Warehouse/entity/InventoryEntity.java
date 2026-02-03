package com.example.Warehouse.entity;

import com.example.Warehouse.enums.InventoryStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inventory")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InventoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;   // Primary Key

    @Column(nullable = false)
    private Long inventoryId;   // Business ID (SKU / item reference)

    @Column(nullable = false)
    private Long warehouseId;

    @Column(nullable = false)
    private String scannedBy;

    @Column(nullable = false)
    private LocalDateTime scannedTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InventoryStatus inventoryStatus;
}
