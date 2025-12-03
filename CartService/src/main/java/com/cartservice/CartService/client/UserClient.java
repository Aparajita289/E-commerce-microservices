package com.cartservice.CartService.client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class UserClient {
    private final RestTemplate restTemplate;

    public Boolean ifUserWithIdExists(Long userId){
        Object user=restTemplate.getForObject("http://USER-SERVICE/api/users/"+userId, Object.class);
        return user != null;
    }
}
