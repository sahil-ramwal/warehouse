package com.example.Warehouse.services;

import com.example.Warehouse.Repo.InventoryRepository;
import com.example.Warehouse.entity.InventoryEntity;
import com.example.Warehouse.enums.InventoryStatus;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
//    private final InventoryEventPublisher eventPublisher;

    @Transactional
    public InventoryEntity checkIn(
            Long inventoryId,
            Long warehouseId,
            String scannedBy
    ) {
        InventoryEntity inventory = inventoryRepository
                .findByInventoryIdAndWarehouseId(inventoryId, warehouseId)
                .orElse(new InventoryEntity());

        inventory.setInventoryId(inventoryId);
        inventory.setWarehouseId(warehouseId);
        inventory.setScannedBy(scannedBy);
        inventory.setScannedTime(LocalDateTime.now());
        inventory.setInventoryStatus(InventoryStatus.CHECKED_IN);

        InventoryEntity saved = inventoryRepository.save(inventory);

//        eventPublisher.publish(
//                new InventoryCheckedInEvent(inventoryId, warehouseId)
  //      );

        return saved;
    }

    @Transactional
    public InventoryEntity checkOut(
            Long inventoryId,
            Long warehouseId,
            String scannedBy
    ) {
        InventoryEntity inventory = inventoryRepository
                .findByInventoryIdAndWarehouseId(inventoryId, warehouseId)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));

        if (inventory.getInventoryStatus() == InventoryStatus.CHECKED_OUT) {
            throw new RuntimeException("Inventory already checked out");
        }

        inventory.setScannedBy(scannedBy);
        inventory.setScannedTime(LocalDateTime.now());
        inventory.setInventoryStatus(InventoryStatus.CHECKED_OUT);

        InventoryEntity saved = inventoryRepository.save(inventory);

//        eventPublisher.publish(
//                new InventoryCheckedOutEvent(inventoryId, warehouseId)
//        );

        return saved;
    }
}
