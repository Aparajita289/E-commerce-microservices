package com.cartservice.CartService.dto;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartResponseDto {
    private Long id;
    private Long userId;
    private Double amount;
    private List<CartItemResponseDto> cartItems=new ArrayList<>();
}
