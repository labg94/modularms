package me.lbenavides.modularms.inventory.listener;

import me.lbenavides.modularms.inventory.service.InventoryService;
import me.lbenavides.modularms.order.api.OrderPlacedEvent;
import org.slf4j.Logger;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

/**
 * Primary adapter for the Inventory module that listens to order events from RabbitMQ
 * and forwards them into the domain service.
 */
@Component
class OrderEventsListener {
    private static final Logger log = org.slf4j.LoggerFactory.getLogger(OrderEventsListener.class);
    private final InventoryService inventoryService;

    OrderEventsListener(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // Listen to the test queue bound with pattern new-order.*
    @RabbitListener(queues = "test.order.queue")
    void onOrderPlaced(@Payload OrderPlacedEvent payload) {
        log.info("Received order placed event: {}", payload);
        inventoryService.handleOrderPlaced(new OrderPlacedEvent(payload.productId(), payload.quantity()));
    }
}
