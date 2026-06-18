package com.InfinityEcommerceWebsite.repository.employeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.employeEntity.Employee;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Long>{
    
} 