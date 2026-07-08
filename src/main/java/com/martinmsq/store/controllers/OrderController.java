package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderDTO;
import com.martinmsq.store.models.OrderStatus;
import com.martinmsq.store.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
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

@Tag(name = "Order", description = "Controller for managing orders")
@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    //USER ENDPOINTS
    
    @Operation(summary = "Create an order", description = "Create a new order for a user.")
    @PostMapping("/orders/user/{userId}")
    public ResponseEntity<OrderDTO> createOrderController(
            @Parameter(description = "User unique identifier") @PathVariable UUID userId) {
        OrderDTO order = orderService.createOrderService(userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @Operation(summary = "Cancel an order", description = "Cancel an existing order by its ID.")
    @PutMapping("/orders/cancel/{id}")
    public ResponseEntity<String> cancelOrderController(
            @Parameter(description = "Order unique identifier") @PathVariable UUID id) {
        orderService.cancelOrderService(id);
        return ResponseEntity.status(HttpStatus.OK).body("Order has been canceled.");
    }

    //ADMIN ENDPOINTS

    @Operation(summary = "Get order by ID", description = "Retrieve an order by its unique ID (admin).")
    @GetMapping("/admin/orders/id/{id}")
    public ResponseEntity<OrderDTO> getOrderByIdAdminController(
            @Parameter(description = "Order unique identifier") @PathVariable UUID id) {
        OrderDTO order = orderService.getOrderByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(order);
    }

    @Operation(summary = "Get orders by user ID", description = "Retrieve paginated orders by user ID (admin).")
    @GetMapping("/admin/orders/user/{userId}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByUserIdAdminController(
            @Parameter(description = "User unique identifier") @PathVariable UUID userId,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByUserIdAdminService(userId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @Operation(summary = "Get orders by username", description = "Retrieve paginated orders by username (admin).")
    @GetMapping("/admin/orders/username/{username}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByUsernameAdminController(
            @Parameter(description = "Username") @PathVariable String username,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByUsernameAdminService(username, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @Operation(summary = "Get orders by total", description = "Retrieve paginated orders with total less than or equal to value (admin).")
    @GetMapping("/admin/orders/total/{total}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByTotalLessThanOrEqualAdminController(
            @Parameter(description = "Maximum total value to filter by") @PathVariable BigDecimal total,
            @ParameterObject
            @PageableDefault(size = 5, sort = "total", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByTotalLessThanOrEqualAdminService(total, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @Operation(summary = "Get orders by purchased date", description = "Retrieve paginated orders by purchase date (admin).")
    @GetMapping("/admin/orders/purchasedAt/{purchasedAt}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByPurchasedAtAdminController(
            @Parameter(description = "Purchase date (YYYY-MM-DD)") @PathVariable String purchasedAt,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        Page<OrderDTO> orders = orderService.getOrdersByPurchasedAtAdminService(startOfDay, endOfDay, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @Operation(summary = "Get orders by total and date", description = "Retrieve paginated orders by total and purchase date (admin).")
    @GetMapping("/admin/orders/total/{total}/purchasedAt/{purchasedAt}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByTotalAndPurchasedAtAdminController(
            @Parameter(description = "Maximum total value to filter by") @PathVariable BigDecimal total,
            @Parameter(description = "Purchase date (YYYY-MM-DD)") @PathVariable String purchasedAt,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        LocalDate date = LocalDate.parse(purchasedAt);
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(23, 59, 59);
        Page<OrderDTO> orders = orderService.getOrdersByTotalAndPurchasedAtAdminService(total, startOfDay, endOfDay, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @Operation(summary = "Get orders by status", description = "Retrieve paginated orders by status (admin).")
    @GetMapping("/admin/orders/status/{status}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByStatusAdminController(
            @Parameter(description = "Order status") @PathVariable String status,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        OrderStatus orderStatus = OrderStatus.valueOf(status);
        Page<OrderDTO> orders = orderService.getOrdersByStatusAdminService(orderStatus, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }
}
