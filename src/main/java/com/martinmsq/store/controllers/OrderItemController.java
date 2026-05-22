package com.martinmsq.store.controllers;

import com.martinmsq.store.DTO.OrderItemDTO;
import com.martinmsq.store.models.OrderItem;
import com.martinmsq.store.service.OrderItemService;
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
    public ResponseEntity<OrderItemDTO> getOrderItemByIdAdminController(@PathVariable String id) {
        OrderItemDTO orderItem = orderItemService.getOrderItemByIdAdminService(UUID.fromString(id));
        return ResponseEntity.ok(orderItem);
    }

    @GetMapping("/admin/orderitems/order/{orderId}")
    public ResponseEntity<List<OrderItemDTO>> getOrderItemsByOrderIdAdminController(@PathVariable String orderId) {
        List<OrderItemDTO> orderItems = orderItemService.getOrderItemsByOrderIdAdminService(UUID.fromString(orderId));
        return ResponseEntity.ok(orderItems);
    }

    @GetMapping("/admin/orderitems/product/{productId}")
    public ResponseEntity<List<OrderItemDTO>> getOrderItemsByProductIdAdminController(@PathVariable String productId) {
        List<OrderItemDTO> orderItems = orderItemService.getOrderItemsByProductIdAdminService(UUID.fromString(productId));
        return ResponseEntity.ok(orderItems);
    }

}
