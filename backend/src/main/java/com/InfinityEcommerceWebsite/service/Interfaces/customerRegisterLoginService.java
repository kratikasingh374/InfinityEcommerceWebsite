package com.InfinityEcommerceWebsite.service.Interfaces;

import com.InfinityEcommerceWebsite.dtos.customerDto.customerRegisterDto;

public interface customerRegisterLoginService {
    String registerCustomer(customerRegisterDto customer);

    String loginCustomer(String email, String password);
}
