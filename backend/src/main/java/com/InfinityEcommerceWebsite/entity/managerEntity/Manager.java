package com.InfinityEcommerceWebsite.entity.managerEntity;
import com.InfinityEcommerceWebsite.entity.productEntity.ProductCategory;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import com.InfinityEcommerceWebsite.entity.branchEntity.Branch;
import com.InfinityEcommerceWebsite.entity.employeEntity.Employee;
import com.InfinityEcommerceWebsite.entity.companyNeedEntities.Owner;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "managers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long managerId;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    private String phoneNumber;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Owner owner;

    @OneToMany(mappedBy = "manager")
    private List<Employee> employees;

    @OneToOne
    @JoinColumn(name = "branch_id")
    private Branch branches;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}