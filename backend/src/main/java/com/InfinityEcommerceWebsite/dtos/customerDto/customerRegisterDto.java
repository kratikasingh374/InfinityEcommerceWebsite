
package com.InfinityEcommerceWebsite.dtos.customerDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

 @Getter
 @Setter
 @NoArgsConstructor
 @AllArgsConstructor
 @Builder
 public class customerRegisterDto {

     @NotBlank(message = "Full name is required")
     @Size(
             min = 3,
             max = 50,
             message = "Full name must be between 3 and 50 characters"
     )
     private String fullName;

     @NotBlank(message = "Email is required")
     @Email(message = "Invalid email format")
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

     @NotBlank(message = "Phone number is required")
     @Pattern(
             regexp = "^[0-9]{10}$",
             message = "Phone number must be exactly 10 digits"
     )
     private String phoneNumber;

     @NotBlank(message = "Address is required")
     @Size(
             min = 5,
             max = 200,
             message = "Address must be between 5 and 200 characters"
     )
     private String address;
 }