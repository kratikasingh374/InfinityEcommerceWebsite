package com.InfinityEcommerceWebsite.entity.customerEntity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customer_wishlists")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerWishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long wishlistId;

    private Integer totalWishlistItems;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}