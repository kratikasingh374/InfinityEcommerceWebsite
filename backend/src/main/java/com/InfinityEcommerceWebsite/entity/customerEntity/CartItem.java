package com.InfinityEcommerceWebsite.entity.customerEntity;

import com.InfinityEcommerceWebsite.entity.productEntity.Products;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cartItemId;

    // quantity of product
    private Integer quantity;

    // quantity * product price
    private Double subtotal;

    // Many items belong to one cart
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private CustomerCart cart;

    // Which product is added
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Products product;
}