package com.userservice.UserService.controller;

import com.userservice.UserService.dto.LoginResponseDto;
import com.userservice.UserService.dto.UserLoginRequestDto;
import com.userservice.UserService.dto.UserRegisterRequestDto;
import com.userservice.UserService.dto.UserResponseDto;
import com.userservice.UserService.security.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody UserLoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authenticationService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> signup(@RequestBody UserRegisterRequestDto userRegisterRequestDto){
        return ResponseEntity.ok(authenticationService.signup(userRegisterRequestDto));
    }
}
