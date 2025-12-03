package com.userservice.UserService.controller;

import com.userservice.UserService.dto.UserLoginRequestDto;
import com.userservice.UserService.dto.UserRegisterRequestDto;
import com.userservice.UserService.dto.UserResponseDto;
import com.userservice.UserService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerNewUser(@RequestBody UserRegisterRequestDto userRegisterRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerNewUser(userRegisterRequestDto));
    }
    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> loginUser(@RequestBody UserLoginRequestDto userLoginRequestDto){
        return ResponseEntity.ok(userService.loginUser(userLoginRequestDto));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long id){
        return ResponseEntity.ok(userService.getUser(id));
    }
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }
    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@RequestBody UserRegisterRequestDto userRegisterRequestDto, @PathVariable Long id){
        return ResponseEntity.ok(userService.updateUser(userRegisterRequestDto,id));
    }
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<String> deactivateUser(@PathVariable Long id){
        userService.deactivateUser(id);
        return ResponseEntity.status(HttpStatus.OK).body("User successfully deactivated");
    }
}
