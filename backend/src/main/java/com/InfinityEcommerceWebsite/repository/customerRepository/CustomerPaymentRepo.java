package com.InfinityEcommerceWebsite.repository.customerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.customerEntity.CustomerPayment;

@Repository
public interface CustomerPaymentRepo extends JpaRepository<CustomerPayment, Long>{

} 