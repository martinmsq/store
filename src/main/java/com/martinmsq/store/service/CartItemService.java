package com.martinmsq.store.service;

import com.martinmsq.store.DTO.CartItemDTO;
import com.martinmsq.store.DTO.CategoryDTO;
import com.martinmsq.store.DTO.ProductDTO;
import com.martinmsq.store.exceptions.ResourceNotFoundException;
import com.martinmsq.store.models.CartItem;
import com.martinmsq.store.models.Product;
import com.martinmsq.store.repo.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    public CartItemService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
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

    //USER SERVICES

    public CartItemDTO getCartItemByIdService(UUID id) {
        CartItem cartItem = cartItemRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("CartItem not found"));
        return convertToCartItemDTO(cartItem);
    }

    public List<CartItemDTO> getCartItemsByCartIdService(UUID cartId) {
        return cartItemRepository.findByCartId(cartId)
                .stream().map(this::convertToCartItemDTO).collect(Collectors.toList());
    }
}
