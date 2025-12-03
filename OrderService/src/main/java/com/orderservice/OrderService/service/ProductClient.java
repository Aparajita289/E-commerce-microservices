package com.orderservice.OrderService.service;

import com.orderservice.OrderService.dto.ProductResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class ProductClient {
    private final RestTemplate restTemplate;

    ProductResponseDto getProductDetailsById(Long productId){
        ProductResponseDto product=restTemplate.getForObject("http://PRODUCT-SERVICE/api/products/"+productId,ProductResponseDto.class);
        return product;
    }
}
