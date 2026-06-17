package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderItemDTO;
import com.martinmsq.store.service.OrderItemService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    //ADMIN ENDPOINTS

    @GetMapping("/admin/orderitems/id/{id}")
    public ResponseEntity<OrderItemDTO> getOrderItemByIdAdminController(@PathVariable UUID id) {
        OrderItemDTO orderItem = orderItemService.getOrderItemByIdAdminService(id);
        return ResponseEntity.status(HttpStatus.OK).body(orderItem);
    }

    @GetMapping("/admin/orderitems/order/{orderId}")
    public ResponseEntity<List<OrderItemDTO>> getOrderItemsByOrderIdAdminController(@PathVariable UUID orderId) {
        List<OrderItemDTO> orderItems = orderItemService.getOrderItemsByOrderIdAdminService(orderId);
        return ResponseEntity.status(HttpStatus.OK).body(orderItems);
    }

    @GetMapping("/admin/orderitems/product/{productId}")
    public ResponseEntity<Page<OrderItemDTO>> getOrderItemsByProductIdAdminController(
            @PathVariable UUID productId,
            @RequestParam(defaultValue = "0")
            @Min(value = 0, message = "The page number cannot be less than zero.")
            int page,
            @RequestParam(defaultValue = "5")
            @Min(value = 1, message = "The page size must be at least 1.")
            @Max(value = 50, message = "The maximum allowed page size is 50.")
            int size) {
        Page<OrderItemDTO> orderItems = orderItemService.getOrderItemsByProductIdAdminService(productId, page, size);
        return ResponseEntity.status(HttpStatus.OK).body(orderItems);
    }
}
