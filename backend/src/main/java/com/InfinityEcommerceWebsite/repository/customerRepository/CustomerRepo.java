package com.InfinityEcommerceWebsite.repository.customerRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.customerEntity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Long>{

} 