package com.userservice.UserService.service;

import com.userservice.UserService.dto.UserLoginRequestDto;
import com.userservice.UserService.dto.UserRegisterRequestDto;
import com.userservice.UserService.dto.UserResponseDto;
import com.userservice.UserService.entity.Role;
import com.userservice.UserService.entity.User;
import com.userservice.UserService.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public UserResponseDto registerNewUser(UserRegisterRequestDto userRegisterRequestDto) {
        if(userRepository.existsByEmail(userRegisterRequestDto.getEmail()))
            throw new IllegalArgumentException("Email already in use, give a different email Id");

        User user=User.builder().name(userRegisterRequestDto.getName()).email(userRegisterRequestDto.getEmail()).phoneNumber(userRegisterRequestDto.getPhoneNumber()).password(userRegisterRequestDto.getPassword()).role(Role.USER).active(true).build();
        userRepository.save(user);
        return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    public UserResponseDto loginUser(UserLoginRequestDto userLoginRequestDto) {
        User user=userRepository.findByName(userLoginRequestDto.getUsername()).orElseThrow(()-> new RuntimeException("User with email not found"));
        if(user.getPassword().equals(userLoginRequestDto.getPassword()))
            return modelMapper.map(user,UserResponseDto.class);
        else
            throw new IllegalArgumentException("Invalid password");
    }

    @Override
    public UserResponseDto getUser(Long id) {
        User user=userRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("User not found"));
        return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> users=userRepository.findAll();
        return users.stream().map(user -> modelMapper.map(user,UserResponseDto.class)).toList();
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(UserRegisterRequestDto userRegisterRequestDto, Long id) {
        User user=userRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("User not found"));
        if(userRegisterRequestDto.getName()!=null)
            user.setName(userRegisterRequestDto.getName());
        if(userRegisterRequestDto.getEmail()!=null)
            user.setEmail(userRegisterRequestDto.getEmail());
        if(userRegisterRequestDto.getPhoneNumber()!=null)
            user.setPhoneNumber(userRegisterRequestDto.getPhoneNumber());
        if(userRegisterRequestDto.getPassword()!=null)
            user.setPassword(userRegisterRequestDto.getPassword());

        return modelMapper.map(user,UserResponseDto.class);
    }

    @Override
    @Transactional
    public void deactivateUser(Long id) {
        User user=userRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("User not found"));
        user.setActive(false);
    }
}
