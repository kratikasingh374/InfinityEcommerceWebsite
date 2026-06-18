package com.InfinityEcommerceWebsite.repository.productRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.productEntity.Products;

@Repository
public interface ProductRepo extends JpaRepository<Products, Long>{
  
} 