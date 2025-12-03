package com.cartservice.CartService.client;

import com.cartservice.CartService.dto.ProductResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ProductClient {
    private final RestTemplate restTemplate;

    public ProductResponseDto getProductById(Long productId){
        System.out.println("here");
        ProductResponseDto product = restTemplate.getForObject("http://PRODUCT-SERVICE/api/products/"+productId, ProductResponseDto.class);
        return product;
    }
}
