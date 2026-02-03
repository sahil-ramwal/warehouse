package com.example.Warehouse.consumer;

import com.example.Warehouse.events.ShipmentEvent;
import com.example.Warehouse.services.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
@Slf4j
public class ShipmentEventConsumer {

    private final InventoryService inventoryService;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "shipment-events",
            groupId = "warehouse-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(String message) throws Exception {

        ShipmentEvent event =
                objectMapper.readValue(message, ShipmentEvent.class);

        log.info("Received ShipmentEvent: {}", event);

        switch (event.getShipmentStatus()) {
            case DISPATCHED -> inventoryService.checkOut(
                    event.getInventoryId(),
                    event.getWarehouseId(),
                    event.getTriggeredBy()
            );

            case DELIVERED, CANCELLED -> inventoryService.checkIn(
                    event.getInventoryId(),
                    event.getWarehouseId(),
                    event.getTriggeredBy()
            );
        }
    }
}
