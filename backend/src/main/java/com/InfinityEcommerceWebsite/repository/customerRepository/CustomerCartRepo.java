package com.InfinityEcommerceWebsite.repository.customerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.customerEntity.CustomerCart;

@Repository
public interface CustomerCartRepo extends JpaRepository<CustomerCart, Long>{

} 