package com.product.ProductService.kafka;

import com.product.ProductService.entity.Product;
import com.product.ProductService.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KafkaConsumerService {

    private final ProductRepository productRepository;

    //@KafkaListener(topics = "order-created-topic", groupId = "group-1", containerFactory = "kafkaListenerContainerFactory")
    @Transactional
    public void consumeOrderCreatedEvent(OrderResponseDto orderResponseDto){
        System.out.println("Received order created event through Kafka");
        List<OrderItemResponse> orderItems = orderResponseDto.getOrderItems();
        for(OrderItemResponse orderItem:orderItems){
            Product product = productRepository.findById(orderItem.getProductId()).orElseThrow(()-> new RuntimeException("OrderItem/Product not found in stock"));
            int updatedQuantity = product.getQuantity() - orderItem.getQuantity();
            if(updatedQuantity<0)
                throw new RuntimeException("Stock unavailable for product " + product.getName());
            product.setQuantity(updatedQuantity);
            productRepository.save(product);
            System.out.println("Stock updated for product "+ product.getName()+" "+product.getId());
        }
    }
}
