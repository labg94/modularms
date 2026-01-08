package me.lbenavides.modularms.inventory.service;

import me.lbenavides.modularms.order.api.OrderPlacedEvent;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class InventoryService {

    private static final Logger log = org.slf4j.LoggerFactory.getLogger(InventoryService.class);

    private final Map<String, Integer> stock = new ConcurrentHashMap<>();

    public InventoryService() {
        // some demo defaults
        stock.put("coffee", 10);
        stock.put("sugar", 20);
    }

    public Map<String, Integer> getAll() {
        return Map.copyOf(stock);
    }

    public void reset() {
        stock.clear();
        stock.put("coffee", 10);
        stock.put("sugar", 20);
    }

    public void handleOrderPlaced(OrderPlacedEvent event) {
        log.info("Order placed for {} x {}", event.productId(), event.quantity());
        stock.merge(event.productId(), -event.quantity(), Integer::sum);
    }
}
