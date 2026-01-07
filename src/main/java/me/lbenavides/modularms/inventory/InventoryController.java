package me.lbenavides.modularms.inventory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    public ResponseEntity<?> all() {
        return ResponseEntity.ok(inventoryService.getAll());
    }

    @PostMapping("/reset")
    public ResponseEntity<?> reset() {
        inventoryService.reset();
        return ResponseEntity.accepted().build();
    }
}
