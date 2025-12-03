package com.cartservice.CartService.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ProductResponseDto {
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
}
