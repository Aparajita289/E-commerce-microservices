package com.cartservice.CartService.service;

import com.cartservice.CartService.dto.AddToCartRequestDto;
import com.cartservice.CartService.dto.CartResponseDto;

import java.util.List;

public interface CartService {
    CartResponseDto addItemToCart(AddToCartRequestDto addToCartRequestDto);
    CartResponseDto updateItemQuantity(Long userId, Long itemId, Integer quantity);
    void removeItemFromCart(Long userId, Long itemId);
    CartResponseDto getAllItemsOfCart(Long userId);
    void clearCart(Long userId);

}
