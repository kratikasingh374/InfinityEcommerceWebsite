package com.InfinityEcommerceWebsite.controller.employeController;
import com.InfinityEcommerceWebsite.dtos.customerDto.customerRegisterDto;
import com.InfinityEcommerceWebsite.dtos.employeDto.employeeRegisterDto;
import com.InfinityEcommerceWebsite.service.employeService.EmployeeRegisterLoginServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class EmployeeRegisterLoginController {

    private final EmployeeRegisterLoginServiceImpl employeeRegisterLoginServiceImpl;


    @PostMapping("/register")
    public ResponseEntity<String> employeeRegister(@RequestBody employeeRegisterDto employee) {
        return ResponseEntity.ok(employeeRegisterLoginServiceImpl.registerCustomer(employee));
    }


    @PostMapping("/login")
    public String loginCustomer(@RequestParam String email, @RequestParam String password) {
        return employeeRegisterLoginServiceImpl.loginCustomer(email,password);
    }
}