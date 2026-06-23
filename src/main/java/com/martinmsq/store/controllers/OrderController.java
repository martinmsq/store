package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderDTO;
import com.martinmsq.store.models.OrderStatus;
import com.martinmsq.store.service.OrderService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
    public ResponseEntity<OrderDTO> createOrderController(@PathVariable UUID userId) {
        OrderDTO order = orderService.createOrderService(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PutMapping("/orders/cancel/{id}")
    public ResponseEntity<String> cancelOrderController(@PathVariable UUID id) {
        orderService.cancelOrderService(id);
        return ResponseEntity.status(HttpStatus.OK).body("Order has been canceled.");
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/orders/id/{id}")
    public ResponseEntity<OrderDTO> getOrderByIdAdminController(@PathVariable UUID id) {
        OrderDTO order = orderService.getOrderByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }

    @GetMapping("/admin/orders/user/{userId}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByUserIdAdminController(
            @PathVariable UUID userId,
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByUserIdAdminService(userId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/admin/orders/username/{username}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByUsernameAdminController(
            @PathVariable String username,
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByUsernameAdminService(username, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/admin/orders/total/{total}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByTotalLessThanOrEqualAdminController(
            @PathVariable BigDecimal total,
            @PageableDefault(size = 5, sort = "total", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByTotalLessThanOrEqualAdminService(total, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/admin/orders/purchasedAt/{purchasedAt}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByPurchasedAtAdminController(
            @PathVariable String purchasedAt,
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        Page<OrderDTO> orders = orderService.getOrdersByPurchasedAtAdminService(startOfDay, endOfDay, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/admin/orders/total/{total}/purchasedAt/{purchasedAt}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByTotalAndPurchasedAtAdminController(
            @PathVariable BigDecimal total,
            @PathVariable String purchasedAt,
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        Page<OrderDTO> orders = orderService.getOrdersByTotalAndPurchasedAtAdminService(total, startOfDay, endOfDay, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/admin/orders/status/{status}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByStatusAdminController(
            @PathVariable String status,
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        OrderStatus orderStatus = OrderStatus.valueOf(status);
        Page<OrderDTO> orders = orderService.getOrdersByStatusAdminService(orderStatus, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }
}
