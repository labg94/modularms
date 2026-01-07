package me.lbenavides.modularms.order;

import me.lbenavides.modularms.order.api.OrderPlacedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ApplicationEventPublisher events;

    public OrderService(ApplicationEventPublisher events) {
        this.events = events;
    }

    public void placeOrder(String productId, int quantity) {
        events.publishEvent(new OrderPlacedEvent(productId, quantity));
    }
}
