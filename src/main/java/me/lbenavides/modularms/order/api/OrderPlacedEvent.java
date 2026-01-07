package me.lbenavides.modularms.order.api;


/**
 * Cross-module event emitted when an order is placed.
 */
public record OrderPlacedEvent(String productId, int quantity) { }
