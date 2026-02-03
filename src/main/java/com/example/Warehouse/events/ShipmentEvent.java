package com.example.Warehouse.events;

import lombok.Data;

@Data
public class ShipmentEvent {
    private Long shipmentId;
    private Long inventoryId;
    private Long warehouseId;
    private ShipmentStatus shipmentStatus;
    private String triggeredBy;
}
