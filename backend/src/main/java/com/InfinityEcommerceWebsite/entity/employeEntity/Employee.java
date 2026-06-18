package com.InfinityEcommerceWebsite.entity.employeEntity;

import com.InfinityEcommerceWebsite.entity.branchEntity.Branch;
import com.InfinityEcommerceWebsite.entity.managerEntity.Manager;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String password;

    private String designation;

    private Double salary;

    private String phoneNumber;

    private LocalDateTime joiningDate;

    @ManyToOne
    @JoinColumn(name = "manager_id")
    private Manager manager;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @PrePersist
    public void prePersist() {
        this.joiningDate = LocalDateTime.now();
    }
}