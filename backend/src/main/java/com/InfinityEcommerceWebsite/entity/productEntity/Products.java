package com.InfinityEcommerceWebsite.entity.productEntity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
public class Products {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 150, message = "Product name must be between 2 and 150 characters")
    @Column(nullable = false, length = 150)
    private String productName;

    @NotBlank(message = "Product description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    @Column(nullable = false, length = 2000)
    private String productDescription;

    @NotBlank(message = "Product summary is required")
    private String productSummary;

    @NotNull(message = "Product price is required")
    @DecimalMin(value = "0.1", message = "Price must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Invalid price format")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal productPrice;

    @NotNull(message = "Product quantity is required")
    @Min(value = 0, message = "Quantity cannot be negative")
    @Column(nullable = false)
    private Integer productQuantity;

    // Many products belong to one category
    @ManyToOne
    @JoinColumn(name = "category_id")
    private ProductCategory category;


    @NotBlank(message = "Product image URL is required")
    @Pattern(
            regexp = "^(http|https)://.*$",
            message = "Enter a valid image URL"
    )
    @Column(nullable = false, length = 500)
    private String productImageUrl;


    @NotBlank(message = "Brand name is required")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String brand;

    @DecimalMin(value = "0.0", message = "Discount cannot be negative")
    private Double discountPercentage = 0.0;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(nullable = false)
    private Boolean inStock = false;

    @DecimalMin(value = "0.0", message = "Rating cannot be negative")
    @DecimalMax(value = "5.0", message = "Rating cannot exceed 5")
    private Double rating = 0.0;

    @Min(value = 0)
    private Integer totalReviews = 0;

    @Size(max = 100)
    private String color;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

}