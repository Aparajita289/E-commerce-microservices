package com.orderservice.OrderService.service;

import com.orderservice.OrderService.dto.*;
import com.orderservice.OrderService.entity.Order;
import com.orderservice.OrderService.entity.OrderItem;
import com.orderservice.OrderService.kafka.KafkaService;
import com.orderservice.OrderService.repository.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;
    private final UserClient userClient;
    private final ModelMapper modelMapper;
    private final ProductClient productClient;
    private final CartClient cartClient;
    private final KafkaService kafkaService;

    @Override
    @Transactional
    public OrderResponseDto createOrderFromCart(Long userId) {
        UserResponseDto user=userClient.getUserById(userId);
        if(user==null || !user.getActive())
            throw new RuntimeException("Invalid user or account");
        CartResponseDto cart=cartClient.getCartForUser(userId);
        if(cart==null || cart.getCartItems().isEmpty())
            throw new RuntimeException("Cart is empty");
        Order order=new Order();
        order.setUserId(userId);
        List<CartItemResponseDto> cartItems=cart.getCartItems();
        double totPrice=0.0;
        for(CartItemResponseDto cartItem:cartItems){
            OrderItem orderItem=OrderItem.builder().productId(cartItem.getProductId()).productName(cartItem.getProductName()).price(cartItem.getPrice()).quantity(cartItem.getQuantity()).build();
            order.getOrderItems().add(orderItem);
            totPrice+=orderItem.getQuantity()*orderItem.getPrice();
        }
        order.setTotalAmount(totPrice);
        orderRepository.save(order);
        //cartClient.clearCart(userId);
        OrderResponseDto orderResponseDto = modelMapper.map(order,OrderResponseDto.class);
        kafkaService.publishOrderCreatedEvent(orderResponseDto);
        return orderResponseDto;
    }

    @Override
    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto orderRequestDto) {
        UserResponseDto user=userClient.getUserById(orderRequestDto.getUserId());
        if(user==null || !user.getActive())
            throw new RuntimeException("Invalid user or account");
        Order order=new Order();
        order.setUserId(user.getId());
        double totPrice=0.0;
        List<OrderItem> items=new ArrayList<>();
        for(OrderItemRequest orderItems:orderRequestDto.getOrderItems()){
            ProductResponseDto product=productClient.getProductDetailsById(orderItems.getProductId());
            if(product==null)
                throw new RuntimeException("product not found");

            OrderItem orderItem=OrderItem.builder().productId(product.getId()).productName(product.getName()).price(product.getPrice()).quantity(product.getQuantity()).build();
            items.add(orderItem);
            totPrice=totPrice+(orderItems.getQuantity()*product.getPrice());
        }
        order.setOrderItems(items);
        order.setTotalAmount(totPrice);
        orderRepository.save(order);
        return modelMapper.map(order,OrderResponseDto.class);
    }

    @Override
    public OrderResponseDto getOrderById(Long id) {
        Order order=orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found"));
        return modelMapper.map(order,OrderResponseDto.class);
    }

    @Override
    public List<OrderResponseDto> getAllOrdersForUser(Long userId) {
        UserResponseDto user=userClient.getUserById(userId);
        if(user==null || !user.getActive())
            throw new RuntimeException("Invalid user or account");
        List<Order> orders=orderRepository.findByUserId(userId);
        return orders.stream().map(order -> modelMapper.map(order,OrderResponseDto.class)).toList();
    }

    @Override
    @Transactional
    public void cancelOrder(Long id) {
        Order order=orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus("CANCELLED");
    }

    @Override
    public List<OrderResponseDto> getAllOrdersAdmin() {
        List<Order> orders=orderRepository.findAll();
        return orders.stream().map(order -> modelMapper.map(order,OrderResponseDto.class)).toList();
    }

    @Override
    @Transactional
    public OrderResponseDto updateOrderStatus(Long id, String status) {
        Order order=orderRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found"));
        order.setStatus(status);
        return modelMapper.map(order,OrderResponseDto.class);
    }

    @Override
    public List<OrderResponseDto> getOrderByStatus(String status) {
        List<Order> orders=orderRepository.findByStatus(status);
        return orders.stream().map(order -> modelMapper.map(order,OrderResponseDto.class)).toList();
    }
}
