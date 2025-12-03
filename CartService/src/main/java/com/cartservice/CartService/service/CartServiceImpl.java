package com.cartservice.CartService.service;

import com.cartservice.CartService.client.ProductClient;
import com.cartservice.CartService.client.UserClient;
import com.cartservice.CartService.dto.AddToCartRequestDto;
import com.cartservice.CartService.dto.CartItemResponseDto;
import com.cartservice.CartService.dto.CartResponseDto;
import com.cartservice.CartService.dto.ProductResponseDto;
import com.cartservice.CartService.entity.Cart;
import com.cartservice.CartService.entity.CartItem;
import com.cartservice.CartService.repository.CartItemRepository;
import com.cartservice.CartService.repository.CartRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService{
    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final UserClient userClient;
    private final ProductClient productClient;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public CartResponseDto addItemToCart(AddToCartRequestDto addToCartRequestDto) {
        if(!userClient.ifUserWithIdExists(addToCartRequestDto.getUserId()))
            throw new RuntimeException("User not found");
        ProductResponseDto product = productClient.getProductById(addToCartRequestDto.getProductId());
        if(product==null)
            throw new RuntimeException("Product not found");
        //cartItemRepository.save(cartItem);
        Cart cart=cartRepository.findByUserId(addToCartRequestDto.getUserId()).orElseGet(()->Cart.builder().userId(addToCartRequestDto.getUserId()).build());
        Optional<CartItem> existingItem = cart.getCartItems().stream().filter(cartItem1 -> cartItem1.getProductId().equals(addToCartRequestDto.getProductId())).findFirst();
        if(existingItem.isPresent()){
            existingItem.get().setQuantity(existingItem.get().getQuantity()+addToCartRequestDto.getQuantity());
        }
        else{
            CartItem cartItem=CartItem.builder().productId(product.getId()).productName(product.getName()).price(product.getPrice()).quantity(product.getQuantity()).cart(cart).build();
            cart.getCartItems().add(cartItem);
        }
        cartRepository.save(cart);
        //CartItemResponseDto cartItemResponseDto=modelMapper.map(cartItem,CartItemResponseDto.class);
        CartResponseDto cartResponseDto = modelMapper.map(cart,CartResponseDto.class);
        //cartResponseDto.getCartItems().add(cartItemResponseDto);
        return cartResponseDto;
    }

    @Override
    @Transactional
    public CartResponseDto updateItemQuantity(Long userId, Long productId, Integer quantity) {
        if(!userClient.ifUserWithIdExists(userId))
            throw new RuntimeException("User not found");
        ProductResponseDto product = productClient.getProductById(productId);
        if(product==null)
            throw new RuntimeException("Product not found");
        Cart cart=cartRepository.findByUserId(userId).orElseThrow(()->new RuntimeException("Cart not found"));
        List<CartItem> cartItems=cart.getCartItems();
        for(CartItem item:cartItems){
            if(item.getProductId().equals(productId))
                item.setQuantity(quantity);
        }
        cartRepository.save(cart);
        return modelMapper.map(cart,CartResponseDto.class);
    }

    @Override
    @Transactional
    public void removeItemFromCart(Long userId, Long productId) {
        if(!userClient.ifUserWithIdExists(userId))
            throw new RuntimeException("User not found");
        ProductResponseDto product = productClient.getProductById(productId);
        if(product==null)
            throw new RuntimeException("Product not found");
        Cart cart=cartRepository.findByUserId(userId).orElseThrow(()->new RuntimeException("Cart not found"));
        List<CartItem> cartItems=cart.getCartItems();
        cartItems.removeIf(item -> item.getProductId().equals(productId));
        cartRepository.save(cart);
    }

    @Override
    @Transactional
    public CartResponseDto getAllItemsOfCart(Long userId) {
        if(!userClient.ifUserWithIdExists(userId))
            throw new RuntimeException("User not found");
        Cart cart=cartRepository.findByUserId(userId).orElseThrow(()->new RuntimeException("Cart not found"));
        return modelMapper.map(cart,CartResponseDto.class);

    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        if(!userClient.ifUserWithIdExists(userId))
            throw new RuntimeException("User not found");
        Cart cart=cartRepository.findByUserId(userId).orElseThrow(()->new RuntimeException("Cart not found"));
        cart.getCartItems().clear();
    }
}
