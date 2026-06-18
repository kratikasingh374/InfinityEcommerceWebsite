package com.InfinityEcommerceWebsite.entity.customerEntity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String fullName;

    @Column(unique = true)
    private String email;

    @NotBlank(message = "Password is required")

    @Size(
            min = 8,
            max = 20,
            message = "Password must be between 8 and 20 characters"
    )

    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,20}$",
            message = "Password must contain at least one uppercase letter, one lowercase letter, one number, and one special character"
    )
    private String password;

    private String phoneNumber;

    private String address;

    private LocalDateTime createdAt;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private CustomerCart customerCart;

    @OneToOne(mappedBy = "customer", cascade = CascadeType.ALL)
    private CustomerWishlist customerWishlist;

    @OneToMany(mappedBy = "customer")
    private List<CustomerOrder> orders;

    @OneToMany(mappedBy = "customer")
    private List<CustomerPayment> payments;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}