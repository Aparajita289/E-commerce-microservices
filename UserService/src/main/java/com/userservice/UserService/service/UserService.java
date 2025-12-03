package com.userservice.UserService.service;

import com.userservice.UserService.dto.UserLoginRequestDto;
import com.userservice.UserService.dto.UserRegisterRequestDto;
import com.userservice.UserService.dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto registerNewUser(UserRegisterRequestDto userRegisterRequestDto);
    UserResponseDto loginUser(UserLoginRequestDto userLoginRequestDto);
    UserResponseDto getUser(Long id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto updateUser(UserRegisterRequestDto userRegisterRequestDto,Long id);
    void deactivateUser(Long id);
}
