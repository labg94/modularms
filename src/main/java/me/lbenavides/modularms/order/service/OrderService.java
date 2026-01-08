package me.lbenavides.modularms.order.service;

import me.lbenavides.modularms.order.api.OrderEventPublisher;
import me.lbenavides.modularms.order.api.OrderPlacedEvent;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderEventPublisher events;

    public OrderService(OrderEventPublisher events) {
        this.events = events;
    }

    public void placeOrder(String productId, int quantity) {
        events.publishOrderPlaced(new OrderPlacedEvent(productId, quantity));
    }
}
