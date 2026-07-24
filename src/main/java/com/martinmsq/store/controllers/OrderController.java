package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderDTO;
import com.martinmsq.store.DTO.RequestOrderDTO;
import com.martinmsq.store.DTO.ResponseOrderDTO;
import com.martinmsq.store.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
    @PostMapping("/orders/user/request")
    public ResponseEntity<ResponseOrderDTO> createOrderController(
            @Parameter(description = "Request order") @Valid @RequestBody RequestOrderDTO request) {
        ResponseOrderDTO order = orderService.createOrderService(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @PostMapping("/orders/payment/validate")
    public ResponseEntity<String> validatePaymentWebhookController() {
        orderService.validatePaymentWebhookService();
        return ResponseEntity.status(HttpStatus.OK).body("success");
    }

    //ADMIN ENDPOINTS

    @Operation(summary = "Get order by ID", description = "Retrieve an order by its unique ID (admin).")
    @GetMapping("/admin/orders/id/{id}")
    public ResponseEntity<OrderDTO> getOrderByIdAdminController(
            @Parameter(description = "Order unique identifier") @PathVariable UUID id) {
        OrderDTO order = orderService.getOrderByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(order);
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

    @Operation(summary = "Get orders by status payment", description = "Retrieve paginated orders by status (admin).")
    @GetMapping("/admin/orders/status/{status}")
    public ResponseEntity<Page<OrderDTO>> getOrdersByStatusAdminController(
            @Parameter(description = "Order status") @PathVariable String status,
            @ParameterObject
            @PageableDefault(size = 5, sort = "purchasedAt", direction = Sort.Direction.DESC) Pageable pageable) {
        Page<OrderDTO> orders = orderService.getOrdersByStatusAdminService(status, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }
}
