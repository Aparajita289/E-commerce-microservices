package com.product.ProductService.controller;

import com.product.ProductService.dto.ProductDto;
import com.product.ProductService.dto.Role;
import com.product.ProductService.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/products")
public class AdminController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDto> addProduct(@RequestBody ProductDto productDto, @RequestHeader("X-User-Role") String role, @RequestHeader("X-User-Id") String userId){
        if(!role.equals("ADMIN"))
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);

        return ResponseEntity.status(HttpStatus.CREATED).body(productService.addProduct(productDto, Long.valueOf(userId)));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> updateProductDetails(@RequestBody ProductDto productDto, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(productService.updateProductDetails(productDto,id));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
    }

}
