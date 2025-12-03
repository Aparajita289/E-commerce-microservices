package com.product.ProductService.service;

import com.product.ProductService.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserClient {
    private final RestTemplate restTemplate;

    public UserDto findUserById(Long userId){
        UserDto userDto=restTemplate.getForObject("http://USER-SERVICE/api/users/"+userId,UserDto.class);
        return userDto;
    }
}
