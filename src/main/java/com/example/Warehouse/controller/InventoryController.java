package com.example.Warehouse.controller;

import com.example.Warehouse.entity.InventoryEntity;
import com.example.Warehouse.services.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/check-in")
    public ResponseEntity<InventoryEntity> checkIn(
            @RequestParam Long inventoryId,
            @RequestParam Long warehouseId,
            @RequestParam String scannedBy
    ) {
        return ResponseEntity.ok(
                inventoryService.checkIn(inventoryId, warehouseId, scannedBy)
        );
    }

    @PostMapping("/check-out")
    public ResponseEntity<InventoryEntity> checkOut(
            @RequestParam Long inventoryId,
            @RequestParam Long warehouseId,
            @RequestParam String scannedBy
    ) {
        return ResponseEntity.ok(
                inventoryService.checkOut(inventoryId, warehouseId, scannedBy)
        );
    }
}
