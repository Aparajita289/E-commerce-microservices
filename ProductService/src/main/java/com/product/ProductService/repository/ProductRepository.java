package com.product.ProductService.repository;


import com.product.ProductService.entity.Category;
import com.product.ProductService.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findByName(String name);

    List<Product> findByCategory(Category category);
}
