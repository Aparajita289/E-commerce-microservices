package com.product.ProductService.service;


import com.product.ProductService.dto.ProductDto;
import com.product.ProductService.dto.Role;
import com.product.ProductService.dto.UserDto;
import com.product.ProductService.entity.Category;
import com.product.ProductService.entity.Product;
import com.product.ProductService.repository.CategoryRepository;
import com.product.ProductService.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImplementation implements ProductService{

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;
    private final UserClient userClient;

    @Override
    @Transactional
    public ProductDto addProduct(ProductDto productDto,Long userId) {
        UserDto userDto=userClient.findUserById(userId);
        if(userDto.getRole().equals(Role.USER))
            throw new RuntimeException("Only Admins can add products");
        Category category = categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new IllegalArgumentException("category not found"));
        Product product=Product.builder().name(productDto.getName()).description(productDto.getDescription()).price(productDto.getPrice()).quantity(productDto.getQuantity()).imageUrl(productDto.getImageUrl()).category(category).build();
        Product savedProduct = productRepository.save(product);
        return modelMapper.map(savedProduct,ProductDto.class);
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    public ProductDto getProductDetails(Long id) {
        Product product=productRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Product not found"));
        return modelMapper.map(product,ProductDto.class);
    }

    @Override
    @Transactional
    @CachePut(value = "products", key = "#id")
    public ProductDto updateProductDetails(ProductDto productDto, Long id) {
        Product product=productRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Product not found"));
        product.setName(productDto.getName());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());
        product.setImageUrl(productDto.getImageUrl());

        if(productDto.getCategoryId()!=null){
            Category category=categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()-> new IllegalArgumentException("Category not found"));
            product.setCategory(category);
        }
        return modelMapper.map(product,ProductDto.class);
    }

    @Override
    @Transactional
    @CacheEvict(value = "products", key = "#id")
    public void deleteProduct(Long id) {
        Product product=productRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Product not found"));
        productRepository.delete(product);
    }

    @Override
    @Cacheable(value = "products", key = "#name")
    public List<ProductDto> searchProductByName(String name) {
        List<Product> products=productRepository.findByName(name);
        return products.stream().map(product -> modelMapper.map(product,ProductDto.class)).toList();
    }

    @Override
    public List<ProductDto> filterByCategory(String category) {
        Category category1 = categoryRepository.findByName(category);
        List<Product> products = productRepository.findByCategory(category1);
        return products.stream().map(product -> modelMapper.map(product,ProductDto.class)).toList();
    }

    @Override
    public Page<ProductDto> getAllProducts(int pages, int size) {
        Pageable pageable = PageRequest.of(pages, size, Sort.by("price"));
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(product -> modelMapper.map(product,ProductDto.class));
    }
}
