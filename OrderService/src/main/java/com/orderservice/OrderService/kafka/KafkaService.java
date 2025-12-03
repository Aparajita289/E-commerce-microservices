package com.orderservice.OrderService.kafka;

import com.orderservice.OrderService.dto.OrderResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaService {

    private final KafkaTemplate<String,OrderResponseDto> kafkaTemplate;

    public void publishOrderCreatedEvent(OrderResponseDto orderResponseDto){
        kafkaTemplate.send("order-created-topic", orderResponseDto);
        System.out.println("Order created event published in Kafka");

    }
}
