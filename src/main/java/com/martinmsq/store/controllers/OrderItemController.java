package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderItemDTO;
import com.martinmsq.store.service.OrderItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "OrderItem", description = "Controller for managing order items")
@RestController
@RequestMapping("api")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    //ADMIN ENDPOINTS

    @Operation(summary = "Get order item by ID", description = "Retrieve an order item by its unique ID (admin).")
    @GetMapping("/admin/orderitems/id/{id}")
    public ResponseEntity<OrderItemDTO> getOrderItemByIdAdminController(@PathVariable UUID id) {
        OrderItemDTO orderItem = orderItemService.getOrderItemByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(orderItem);
    }

    @Operation(summary = "Get order items by order ID", description = "Retrieve all order items for a given order (admin).")
    @GetMapping("/admin/orderitems/order/{orderId}")
    public ResponseEntity<List<OrderItemDTO>> getOrderItemsByOrderIdAdminController(@PathVariable UUID orderId) {
        List<OrderItemDTO> orderItems = orderItemService.getOrderItemsByOrderIdAdminService(orderId);
        return ResponseEntity.status(HttpStatus.OK).body(orderItems);
    }

    @Operation(summary = "Get order items by product ID", description = "Retrieve paginated order items by product ID (admin).")
    @GetMapping("/admin/orderitems/product/{productId}")
    public ResponseEntity<Page<OrderItemDTO>> getOrderItemsByProductIdAdminController(
            @PathVariable UUID productId,
            @ParameterObject
            @PageableDefault(size = 5) Pageable pageable) {
        Page<OrderItemDTO> orderItems = orderItemService.getOrderItemsByProductIdAdminService(productId, pageable);
        return ResponseEntity.status(HttpStatus.OK).body(orderItems);
    }
}
