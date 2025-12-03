package com.cartservice.CartService.controller;

import com.cartservice.CartService.dto.AddToCartRequestDto;
import com.cartservice.CartService.dto.CartItemResponseDto;
import com.cartservice.CartService.dto.CartResponseDto;
import com.cartservice.CartService.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping
    public ResponseEntity<CartResponseDto> addItemToCart(@RequestBody AddToCartRequestDto cartRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(cartService.addItemToCart(cartRequestDto));
    }
    @PatchMapping("/{userId}/update/{productId}")
    public ResponseEntity<CartResponseDto> updateItemQuantity(@PathVariable Long userId,@PathVariable Long productId, @RequestParam Integer quantity){
        return ResponseEntity.ok(cartService.updateItemQuantity(userId,productId,quantity));
    }
    @DeleteMapping("/{userId}/remove/{productId}")
    public ResponseEntity<String> deleteItem(@PathVariable Long userId,@PathVariable Long productId){
        cartService.removeItemFromCart(userId, productId);
        return ResponseEntity.ok("Item successfully deleted");
    }
    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDto> getAllItemsFromCart(@PathVariable Long userId){
        return ResponseEntity.ok(cartService.getAllItemsOfCart(userId));
    }
    @DeleteMapping("/{userId}")
    public ResponseEntity<String> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok("Cart successfully cleared");
    }
}
