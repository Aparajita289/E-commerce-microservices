package com.product.ProductService.service;

import com.product.ProductService.dto.ProductDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {
    ProductDto addProduct(ProductDto productDto,Long userId);

    ProductDto getProductDetails(Long id);

    ProductDto updateProductDetails(ProductDto productDto, Long id);

    void deleteProduct(Long id);

    List<ProductDto> searchProductByName(String name);

    List<ProductDto> filterByCategory(String category);

    Page<ProductDto> getAllProducts(int pages, int size);
}
