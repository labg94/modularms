package me.lbenavides.modularms.inventory.controller;

import me.lbenavides.modularms.inventory.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/inventory")
class InventoryController {

    private final InventoryService inventoryService;

    InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping
    Map<String,Integer> all() {
        return inventoryService.getAll();
    }

    @PostMapping("/reset")
    @ResponseStatus(HttpStatus.ACCEPTED)
    void reset() {
        inventoryService.reset();
    }
}
