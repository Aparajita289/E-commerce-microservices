package com.orderservice.OrderService.service;

import com.orderservice.OrderService.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserClient {
    private final RestTemplate restTemplate;

    UserResponseDto getUserById(Long userId){
        UserResponseDto user=restTemplate.getForObject("http://USER-SERVICE/api/users/"+userId,UserResponseDto.class);
        return user;
    }
}
