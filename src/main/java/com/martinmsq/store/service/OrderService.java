package com.martinmsq.store.service;

import com.martinmsq.store.DTO.*;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Order;
import com.martinmsq.store.models.OrderItem;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.OrderRepository;
import com.martinmsq.store.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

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

    private OrderDTO convertToDTO(Order order) {
        if (order == null) return null;
        List<OrderItemDTO> items = null;
        if (order.getOrderItems() != null) {
            items = order.getOrderItems().stream()
                    .map(this::convertToOrderItemDTO)
                    .collect(Collectors.toList());
        }
        return new OrderDTO(
                order.getId(),
                order.getCustomerName(),
                order.getCustomerEmail(),
                order.getCustomerPhone(),
                order.getMpPaymentId(),
                order.getMpPaymentStatus(),
                order.getTotal(),
                order.getPurchasedAt(),
                items
        );
    }

    // USER SERVICES

    @Transactional
    public ResponseOrderDTO createOrderService(RequestOrderDTO request) {
        Order order = new Order();
        order.setCustomerName(request.customerName());
        order.setCustomerEmail(request.customerEmail());
        order.setCustomerPhone(request.customerPhone());
        order.setMpPaymentId(null);
        order.setMpPaymentStatus("PENDING");
        //order.setPurchasedAt(LocalDateTime.now());

        List<OrderItem> orderItems = request.cartItems().stream().map(cartItem -> {
            Product product = productRepository.findById(cartItem.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + cartItem.productId()));
            if (product.getStock() < cartItem.quantity()) {
                throw new IllegalStateException("Not enough stock for product: " + product.getTitle());
            }

            // Quit stock for order items
            product.setStock(product.getStock() - cartItem.quantity());

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.quantity());
            orderItem.setPurchaseAtPrice(product.getPrice());
            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);

        BigDecimal total = orderItems.stream()
                .map(item -> item.getPurchaseAtPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        order.setTotal(total);

        Order savedOrder = orderRepository.save(order);

        // TODO: Implement payment processing logic here (MERCADO PAGO).
        String mpPreferenceId = "";

        return new ResponseOrderDTO(
                savedOrder.getId(),
                savedOrder.getCustomerName(),
                savedOrder.getCustomerEmail(),
                savedOrder.getCustomerPhone(),
                mpPreferenceId,
                savedOrder.getTotal()
        );
    }

    public void validatePaymentWebhookService(){
        // TODO: procesar tanto si el pago fue aceptado como si no
        /*
        // Restore stock for cancelled order items
        if (order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                Product product = item.getProduct();
                if (product == null) {
                    throw new ResourceNotFoundException("Product not found for order item: " + item.getId());
                }
                product.setStock(product.getStock() + item.getQuantity());
            }
        }
        orderRepository.save(order);
         */

    }

    // ADMIN SERVICES

    public OrderDTO getOrderByIdAdminService(UUID id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return convertToDTO(order);
    }

    public Page<OrderDTO> getOrdersByTotalLessThanOrEqualAdminService(BigDecimal total, Pageable pageable) {
        return orderRepository.findByTotalLessThanEqual(total, pageable).map(this::convertToDTO);
    }

    public Page<OrderDTO> getOrdersByPurchasedAtAdminService(LocalDateTime start, LocalDateTime end, Pageable pageable) {
        return orderRepository.findByPurchasedAtBetween(start, end, pageable).map(this::convertToDTO);
    }

    public Page<OrderDTO> getOrdersByTotalAndPurchasedAtAdminService(BigDecimal total, LocalDateTime start, LocalDateTime end, Pageable pageable) {
        return orderRepository.findByTotalLessThanEqualAndPurchasedAtBetween(total, start, end, pageable).map(this::convertToDTO);
    }

    public Page<OrderDTO> getOrdersByStatusAdminService( String status, Pageable pageable) {
        return orderRepository.findByMpPaymentStatus(status, pageable).map(this::convertToDTO);
    }
}
