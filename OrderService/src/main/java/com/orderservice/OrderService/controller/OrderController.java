package com.orderservice.OrderService.controller;

import com.orderservice.OrderService.dto.OrderRequestDto;
import com.orderservice.OrderService.dto.OrderResponseDto;
import com.orderservice.OrderService.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderRequestDto orderRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(orderRequestDto));
    }
    @PostMapping("/{userId}")
    public ResponseEntity<OrderResponseDto> createOrderFomCart(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrderFromCart(userId));
    }
    @GetMapping("{id}")
    public ResponseEntity<OrderResponseDto> getOrderById(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getOrderById(id));
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDto>> getAllOrdersForUser(@PathVariable Long userId){
        return ResponseEntity.ok(orderService.getAllOrdersForUser(userId));
    }
    @PutMapping("/{id}/cancel")
    public ResponseEntity<String> cancelOrder(@PathVariable Long id){
        orderService.cancelOrder(id);
        return ResponseEntity.ok("Order successfully cancelled");
    }
    @GetMapping
    public ResponseEntity<List<OrderResponseDto>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrdersAdmin());
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<OrderResponseDto> updateOrderStatus(@PathVariable Long id, @RequestBody Map<String,String> requestBody){
        String status=requestBody.get("status");
        if(status==null || status.isEmpty())
            throw new IllegalArgumentException("Status cannot be null or empty");
        return ResponseEntity.ok(orderService.updateOrderStatus(id,status));
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponseDto>> getOrderByStatus(@PathVariable String status){
        return ResponseEntity.ok(orderService.getOrderByStatus(status));
    }
}
