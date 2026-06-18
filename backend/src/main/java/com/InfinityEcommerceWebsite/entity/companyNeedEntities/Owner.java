package com.InfinityEcommerceWebsite.entity.companyNeedEntities;


import com.InfinityEcommerceWebsite.entity.branchEntity.Branch;
import com.InfinityEcommerceWebsite.entity.managerEntity.Manager;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "owners")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private String phoneNumber;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Branch> branches;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    private List<Manager> managers;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}