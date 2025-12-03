package com.product.ProductService.config;

import org.modelmapper.ModelMapper;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class MapperConfig {

    @Bean
    public ModelMapper modelMapper(){

        // Map product → ProductDto manually
//        mapper.typeMap(Product.class, ProductDto.class).addMappings(m -> {
//            m.map(Product::getCategory, ProductDto::setCategoryDto);
//        });

        return new ModelMapper();
    }
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
