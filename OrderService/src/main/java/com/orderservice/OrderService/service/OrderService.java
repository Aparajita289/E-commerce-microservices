package com.orderservice.OrderService.service;

import com.orderservice.OrderService.dto.OrderRequestDto;
import com.orderservice.OrderService.dto.OrderResponseDto;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrderFromCart(Long userId);
    OrderResponseDto createOrder(OrderRequestDto orderRequestDto);
    OrderResponseDto getOrderById(Long id);
    List<OrderResponseDto> getAllOrdersForUser(Long userId);
    void cancelOrder(Long id);
    List<OrderResponseDto> getAllOrdersAdmin();
    OrderResponseDto updateOrderStatus(Long id, String status);
    List<OrderResponseDto> getOrderByStatus(String status);
}
