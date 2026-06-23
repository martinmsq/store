package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.OrderDTO;
import com.martinmsq.store.DTO.OrderItemDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Order;
import com.martinmsq.store.models.OrderItem;
import com.martinmsq.store.models.OrderStatus;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.models.Cart;
import com.martinmsq.store.models.User;
import com.martinmsq.store.repo.OrderRepository;
import com.martinmsq.store.repo.CartRepository;
import com.martinmsq.store.repo.UserRepository;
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
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, CartRepository cartRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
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

    private OrderDTO convertToDTO(Order order) {
        if (order == null) return null;
        List<OrderItemDTO> items = null;
        if (order.getOrderItems() != null) {
            items = order.getOrderItems().stream()
                    .map(this::convertToOrderItemDTO)
                    .collect(Collectors.toList());
        }
        UUID userId = order.getUser() != null ? order.getUser().getId() : null;
        return new OrderDTO(
                order.getId(),
                userId,
                order.getTotal(),
                order.getStatus(),
                order.getPurchasedAt(),
                items
        );
    }

    // USER SERVICES

    @Transactional
    public OrderDTO createOrderService(UUID userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Cart cart = cartRepository.findByUserId(userId).orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));

        if (cart == null || cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
            throw new ResourceNotFoundException("Cart is empty or not found");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.COMPLETED);
        //order.setPurchasedAt(LocalDateTime.now());

        List<OrderItem> orderItems = cart.getCartItems().stream().map(cartItem -> {
            Product product = cartItem.getProduct();
            if (product.getStock() < cartItem.getQuantity()) {
                throw new IllegalStateException("Not enough stock for product: " + product.getTitle());
            }

            // Quit stock for order items
            product.setStock(product.getStock() - cartItem.getQuantity());

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPurchaseAtPrice(cartItem.getProduct().getPrice());
            return orderItem;
        }).collect(Collectors.toList());

        order.setOrderItems(orderItems);

        BigDecimal total = orderItems.stream()
                .map(item -> item.getPurchaseAtPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        order.setTotal(total);

        Order savedOrder = orderRepository.save(order);

        // Empty cart
        cart.getCartItems().clear();
        cart.setLastUpdated(LocalDateTime.now());
        cartRepository.save(cart);

        return convertToDTO(savedOrder);
    }

    @Transactional
    public void cancelOrderService(UUID id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        
        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Order is already cancelled");
        }
        
        order.setStatus(OrderStatus.CANCELLED);
        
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
    }

    // ADMIN SERVICES

    public OrderDTO getOrderByIdAdminService(UUID id) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        return convertToDTO(order);
    }

    public Page<OrderDTO> getOrdersByUserIdAdminService(UUID userId, Pageable pageable) {
        return orderRepository.findByUserId(userId, pageable).map(this::convertToDTO);
    }

    public Page<OrderDTO> getOrdersByUsernameAdminService(String username, Pageable pageable) {
        return orderRepository.findByUserUsername(username, pageable).map(this::convertToDTO);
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

    public Page<OrderDTO> getOrdersByStatusAdminService(OrderStatus status, Pageable pageable) {
        return orderRepository.findByStatus(status, pageable).map(this::convertToDTO);
    }
}
