package com.cartservice.CartService.dto;

import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddToCartRequestDto {
    private Long userId;
    private Long productId;
    private Integer quantity;
}
