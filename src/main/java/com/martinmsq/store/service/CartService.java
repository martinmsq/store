package com.martinmsq.store.service;

import com.martinmsq.store.DTO.AddToCartDTO;
import com.martinmsq.store.DTO.CartDTO;
import com.martinmsq.store.DTO.CartItemDTO;
import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.Cart;
import com.martinmsq.store.models.CartItem;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.CartRepository;
import com.martinmsq.store.repo.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository, ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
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
                product.getId(), product.getTitle(),
                product.getDescription(), product.getPrice(),
                product.getDimensions(), product.getStock(),
                product.getThumbnailUrl(), product.getFileUrl(),
                product.getFileSize(), product.getFormat(),
                product.getCreatedAt(), product.getEnabled(),
                categoryDTOs
        );
    }

    private CartItemDTO convertToCartItemDTO(CartItem item) {
        if (item == null) return null;
        return new CartItemDTO(
                item.getId(),
                item.getQuantity(),
                convertToProductDTO(item.getProduct())
        );
    }

    private CartDTO convertToDTO(Cart cart) {
        if (cart == null) return null;
        List<CartItemDTO> items = null;
        if (cart.getCartItems() != null) {
            items = cart.getCartItems().stream()
                    .map(this::convertToCartItemDTO)
                    .collect(Collectors.toList());
        }
        UUID userId = cart.getUser() != null ? cart.getUser().getId() : null;
        return new CartDTO(
                cart.getId(),
                userId,
                cart.getLastUpdated(),
                items
        );
    }

    //USER SERVICES

    public CartDTO getCartByIdService(UUID id) {
        Cart cart = cartRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart not found."));
        return convertToDTO(cart);
    }

    public CartDTO getCartByUserIdService(UUID userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));
        return convertToDTO(cart);
    }

    public CartDTO addItemToCartService(UUID userId, AddToCartDTO request) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));

        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + request.getProductId()));

        if (cart.getCartItems() == null) {
            cart.setCartItems(new ArrayList<>());
        }

        Optional<CartItem> existingItem = cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(request.getProductId()))
                .findFirst();

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + request.getQuantity());
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(request.getQuantity());
            cart.getCartItems().add(newItem);
        }

        cart.setLastUpdated(LocalDateTime.now());
        Cart savedCart = cartRepository.save(cart);
        return convertToDTO(savedCart);
    }

    public CartDTO updateItemQuantityService(UUID userId, UUID productId, Integer quantity) {
        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));

        if (cart.getCartItems() != null) {
            cart.getCartItems().stream()
                    .filter(item -> item.getProduct().getId().equals(productId))
                    .findFirst()
                    .ifPresentOrElse(item -> item.setQuantity(quantity),
                            () -> {
                                throw new ResourceNotFoundException("Cart item not found for user: " + userId);
                            });
        }else {
            throw new ResourceNotFoundException("Cart item not found for user: " + userId);
        }

        cart.setLastUpdated(LocalDateTime.now());
        Cart savedCart = cartRepository.save(cart);
        return convertToDTO(savedCart);
    }

    public void removeItemFromCartService(UUID userId, UUID productId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));

        if (cart.getCartItems() != null) {
            cart.getCartItems().stream()
                    .filter(item -> item.getProduct().getId().equals(productId))
                    .findFirst()
                    .ifPresentOrElse(item -> cart.getCartItems()
                            .remove(item),
                            () -> {
                        throw new ResourceNotFoundException("Cart item not found for user: " + userId);
                    });
        }else {
            throw new ResourceNotFoundException("Cart item not found for user: " + userId);
        }

        cart.setLastUpdated(LocalDateTime.now());
        cartRepository.save(cart);
    }

    public void emptyCartService(UUID userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + userId));

        if (cart.getCartItems() != null) {
            cart.getCartItems().clear();
        }

        cart.setLastUpdated(LocalDateTime.now());
        cartRepository.save(cart);
    }

    // ADMIN SERVICES

    public CartDTO getCartByUsernameAdminService(String username) {
        Cart cart = cartRepository.findByUser_Username(username)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user: " + username));
        return convertToDTO(cart);
    }
}
