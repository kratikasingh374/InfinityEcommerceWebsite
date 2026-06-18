package com.InfinityEcommerceWebsite.repository.customerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.customerEntity.CustomerWishlist;

@Repository
public interface CustomerWishlistRepo extends JpaRepository<CustomerWishlist, Long>{
    
} 