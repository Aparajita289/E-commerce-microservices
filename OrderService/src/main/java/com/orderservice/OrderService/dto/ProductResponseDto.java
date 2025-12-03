package com.orderservice.OrderService.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ProductResponseDto {
    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private Integer quantity;
    private Long categoryId;
}
