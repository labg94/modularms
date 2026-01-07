package me.lbenavides.modularms.order.api;


import org.springframework.modulith.events.Externalized;

/**
 * Cross-module event emitted when an order is placed.
 */
@Externalized("new-order::#{#this.productId()}")
public record OrderPlacedEvent(String productId, int quantity) { }
