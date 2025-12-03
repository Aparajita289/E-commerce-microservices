package com.userservice.UserService.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRegisterRequestDto {
    @NotBlank
    private String name;
    @Email
    private String email;
    @NotBlank
    private String phoneNumber;
    @NotBlank
    private String password;

}
