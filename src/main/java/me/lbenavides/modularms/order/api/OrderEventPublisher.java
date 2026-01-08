package me.lbenavides.modularms.order.api;

/**
 * Primary port for publishing order-related domain events.
 */
public interface OrderEventPublisher {

    void publishOrderPlaced(OrderPlacedEvent event);
}
