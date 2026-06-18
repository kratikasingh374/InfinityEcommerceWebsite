package com.InfinityEcommerceWebsite.entity.branchEntity;


import com.InfinityEcommerceWebsite.entity.employeEntity.Employee;
import com.InfinityEcommerceWebsite.entity.managerEntity.Manager;
import com.InfinityEcommerceWebsite.entity.companyNeedEntities.Owner;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "branches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    private String branchName;

    private String city;

    private String state;

    private String country;

    private String pinCode;

    @OneToOne
    @JoinColumn(name = "manager_id")
    private Manager manager;

    @OneToMany(mappedBy = "branch")
    private List<Employee> employees;
}