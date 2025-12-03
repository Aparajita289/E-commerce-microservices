package com.product.ProductService.controller;


import com.product.ProductService.dto.ProductDto;
import com.product.ProductService.service.CacheService;
import com.product.ProductService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final CacheService cacheService;

//    @PostMapping
//    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto,@RequestParam Long userId){
//        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addProduct(productDto,userId));
//    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductDetails(@PathVariable Long id){
        return ResponseEntity.ok(productService.getProductDetails(id));
    }
    @GetMapping
    public ResponseEntity<Page<ProductDto>> getAllProducts(@RequestParam(name = "pageNumber",defaultValue = "0",required = false) int page, @RequestParam(name = "pageSize", defaultValue = "3", required = false) int size){
        return ResponseEntity.ok(productService.getAllProducts(page, size));
    }
    @GetMapping("/search")
    public ResponseEntity<List<ProductDto>> searchByName(@RequestParam String name){
        return ResponseEntity.ok(productService.searchProductByName(name));
    }
    @GetMapping("/filter/{category}")
    public ResponseEntity<List<ProductDto>> filterByCategory(@PathVariable String category){
        return ResponseEntity.ok(productService.filterByCategory(category));
    }
    @GetMapping("/getCache")
    public void getCache(){
        cacheService.getCacheContent("products");
    }
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProductDetails(@RequestBody ProductDto productDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.updateProductDetails(productDto,id));
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }
}
