package com.InfinityEcommerceWebsite.dtos.customerDto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class customerPaymentDTO {

    private String paymentMethod;

    private Double amount;
}