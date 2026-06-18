package com.InfinityEcommerceWebsite.service.Interfaces;

import com.InfinityEcommerceWebsite.dtos.employeDto.employeeRegisterDto;

public interface employeeRegisterLoginService {
    String registerCustomer(employeeRegisterDto employee);

    String loginCustomer(String email, String password);
}
