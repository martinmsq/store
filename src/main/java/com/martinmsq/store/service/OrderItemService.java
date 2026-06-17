package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.OrderItemDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.OrderItem;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.OrderItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    private ProductDTO convertToProductDTO(Product product) {
        if (product == null) return null;
        List<CategoryDTO> categoryDTOs = null;
        if (product.getCategories() != null) {
            categoryDTOs = product.getCategories().stream()
                    .map(c -> new CategoryDTO(c.getId(), c.getName()))
                    .collect(Collectors.toList());
        }
        return new ProductDTO(
                product.getId(), product.getTitle(), product.getDescription(),
                product.getPrice(), product.getDimensions(), product.getStock(),
                product.getThumbnailUrl(), product.getFileUrl(), product.getFileSize(),
                product.getFormat(), product.getCreatedAt(), product.getEnabled(),
                categoryDTOs
        );
    }

    private OrderItemDTO convertToOrderItemDTO(OrderItem item) {
        if (item == null) return null;
        return new OrderItemDTO(
                item.getId(),
                item.getQuantity(),
                item.getPurchaseAtPrice(),
                convertToProductDTO(item.getProduct())
        );
    }

    // ADMIN SERVICES

    public OrderItemDTO getOrderItemByIdAdminService(UUID id) {
        OrderItem orderItem = orderItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("OrderItem not found"));
        return convertToOrderItemDTO(orderItem);
    }

    public List<OrderItemDTO> getOrderItemsByOrderIdAdminService(UUID orderId) {
        List<OrderItem> orderItems = orderItemRepository.findByOrderId(orderId);
        return orderItems.stream()
                .map(this::convertToOrderItemDTO)
                .collect(Collectors.toList());
    }

    public Page<OrderItemDTO> getOrderItemsByProductIdAdminService(UUID productId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<OrderItem> orderItems = orderItemRepository.findByProductId(productId, pageable);
        return orderItems.map(this::convertToOrderItemDTO);
    }
}
