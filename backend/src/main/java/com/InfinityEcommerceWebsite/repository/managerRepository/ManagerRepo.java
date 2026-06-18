package com.InfinityEcommerceWebsite.repository.managerRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.InfinityEcommerceWebsite.entity.managerEntity.Manager;

@Repository
public interface ManagerRepo extends JpaRepository<Manager, Long>{
    
} 