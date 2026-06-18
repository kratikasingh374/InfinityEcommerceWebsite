package com.InfinityEcommerceWebsite.repository.customerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.customerEntity.CustomerOrder;

@Repository
public interface CustomerOrderRepo extends JpaRepository<CustomerOrder, Long>{

} 