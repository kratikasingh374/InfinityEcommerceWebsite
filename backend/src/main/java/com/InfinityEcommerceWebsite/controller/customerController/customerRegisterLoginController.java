package com.InfinityEcommerceWebsite.controller.customerController;
import com.InfinityEcommerceWebsite.dtos.customerDto.customerRegisterDto;
import com.InfinityEcommerceWebsite.service.customerService.CustomerRegisterLoginServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class customerRegisterLoginController {

    private final CustomerRegisterLoginServiceImpl customerRegisterLoginServiceImpl;


    @PostMapping("/register")
    public ResponseEntity<String> customerRegister(@RequestBody customerRegisterDto customer) {
        return ResponseEntity.ok(customerRegisterLoginServiceImpl.registerCustomer(customer));
    }


    @PostMapping("/login")
    public String loginCustomer(@RequestParam String email, @RequestParam String password) {
        return customerRegisterLoginServiceImpl.loginCustomer(email,password);
    }
}
