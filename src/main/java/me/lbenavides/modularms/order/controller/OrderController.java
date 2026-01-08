package me.lbenavides.modularms.order.controller;

import me.lbenavides.modularms.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

record OrderRequest(String productId, Integer quantity) {}

@RestController
@RequestMapping("/orders")
class OrderController {

    private final OrderService orderService;

    OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    ResponseEntity<?> place(@RequestBody OrderRequest request) {
        if (request.productId() == null || request.productId().isBlank()) {
            return ResponseEntity.badRequest().body("productId is required");
        }
        int qty = request.quantity() == null ? 1 : Math.max(0, request.quantity());
        orderService.placeOrder(request.productId(), qty);
        return ResponseEntity.accepted().build();
    }
}
