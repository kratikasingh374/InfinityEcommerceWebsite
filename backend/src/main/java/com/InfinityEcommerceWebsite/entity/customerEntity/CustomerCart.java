package com.InfinityEcommerceWebsite.entity.customerEntity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customer_carts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerCart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartId;

    private Integer totalItems = 0;

    private Double totalPrice = 0.0;

    // One customer has one cart
    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Cart contains many cart items
    @OneToMany(
            mappedBy = "cart",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CartItem> items = new ArrayList<>();
}