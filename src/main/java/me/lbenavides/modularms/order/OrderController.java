package me.lbenavides.modularms.order;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

record OrderRequest(String productId, Integer quantity) {}

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<?> place(@RequestBody OrderRequest request) {
        if (request.productId() == null || request.productId().isBlank()) {
            return ResponseEntity.badRequest().body("productId is required");
        }
        int qty = request.quantity() == null ? 1 : Math.max(0, request.quantity());
        orderService.placeOrder(request.productId(), qty);
        return ResponseEntity.accepted().build();
    }
}
