package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderDTO;
import com.martinmsq.store.models.OrderStatus;
import com.martinmsq.store.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    //USER ENDPOINTS
    
    @PostMapping("/orders/user/{userId}")
    public ResponseEntity<OrderDTO> createOrderController(@PathVariable String userId) {
        OrderDTO order = orderService.createOrderService(UUID.fromString(userId));
        return ResponseEntity.ok(order);
    }

    @DeleteMapping("/orders/id/{id}")
    public ResponseEntity<String> deleteOrderController(@PathVariable String id) {
        orderService.deleteOrderService(UUID.fromString(id));
        return ResponseEntity.ok("Order deleted successfully");
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/orders/id/{id}")
    public ResponseEntity<OrderDTO> getOrderByIdAdminController(@PathVariable String id) {
        OrderDTO order = orderService.getOrderByIdAdminService(UUID.fromString(id));
        return ResponseEntity.ok(order);
    }

    @GetMapping("/admin/orders/user/{userId}")
    public ResponseEntity<List<OrderDTO>> getOrdersByUserIdAdminController(@PathVariable String userId) {
        List<OrderDTO> orders = orderService.getOrdersByUserIdAdminService(UUID.fromString(userId));
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/admin/orders/username/{username}")
    public ResponseEntity<List<OrderDTO>> getOrdersByUsernameAdminController(@PathVariable String username) {
        List<OrderDTO> orders = orderService.getOrdersByUsernameAdminService(username);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/admin/orders/total/{total}")
    public ResponseEntity<List<OrderDTO>> getOrdersByTotalLessThanOrEqualAdminController(@PathVariable BigDecimal total) {
        List<OrderDTO> orders = orderService.getOrdersByTotalLessThanOrEqualAdminService(total);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/admin/orders/purchasedAt/{purchasedAt}")
    public ResponseEntity<List<OrderDTO>> getOrdersByPurchasedAtAdminController(@PathVariable String purchasedAt) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        List<OrderDTO> orders = orderService.getOrdersByPurchasedAtAdminService(startOfDay, endOfDay);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/admin/orders/total/{total}/purchasedAt/{purchasedAt}")
    public ResponseEntity<List<OrderDTO>> getOrdersByTotalAndPurchasedAtAdminController(@PathVariable BigDecimal total, @PathVariable String purchasedAt) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        List<OrderDTO> orders = orderService.getOrdersByTotalAndPurchasedAtAdminService(total, startOfDay, endOfDay);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/admin/orders/status/{status}")
    public ResponseEntity<List<OrderDTO>> getOrdersByStatusAdminController(@PathVariable String status) {
        OrderStatus orderStatus = OrderStatus.valueOf(status);
        List<OrderDTO> orders = orderService.getOrdersByStatusAdminService(orderStatus);
        return ResponseEntity.ok(orders);
    }

}
