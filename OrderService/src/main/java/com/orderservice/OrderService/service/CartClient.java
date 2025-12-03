package com.orderservice.OrderService.service;

import com.orderservice.OrderService.dto.CartResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class CartClient {
     private final RestTemplate restTemplate;

     public CartResponseDto getCartForUser(Long userId){
         return restTemplate.getForObject("http://CART-SERVICE/api/cart/"+userId, CartResponseDto.class);
     }

     public void clearCart(Long userId){
         restTemplate.delete("http://CART-SERVICE/api/cart/"+userId);
     }
}
