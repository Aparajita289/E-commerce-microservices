package com.userservice.UserService.security;

import com.userservice.UserService.dto.LoginResponseDto;
import com.userservice.UserService.dto.UserLoginRequestDto;
import com.userservice.UserService.dto.UserRegisterRequestDto;
import com.userservice.UserService.dto.UserResponseDto;
import com.userservice.UserService.entity.OAuth2ProviderType;
import com.userservice.UserService.entity.Role;
import com.userservice.UserService.entity.User;
import com.userservice.UserService.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final AuthenticationUtil authenticationUtil;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(UserLoginRequestDto loginRequestDto){
        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );
        User user = (User) authentication.getPrincipal();

        String jwtToken=authenticationUtil.generateJwtToken(user);

        return new LoginResponseDto(jwtToken, user.getId());
    }
    public UserResponseDto signup(UserRegisterRequestDto userRegisterRequestDto){
        User user=userRepository.findByName(userRegisterRequestDto.getName()).orElse(null);
        if(user!=null)
            throw new IllegalArgumentException("User already exists");
        user = User.builder().name(userRegisterRequestDto.getName()).email(userRegisterRequestDto.getEmail())
                .phoneNumber(userRegisterRequestDto.getPhoneNumber()).password(passwordEncoder.encode(userRegisterRequestDto.getPassword()))
                .role(Role.ADMIN).build();
        userRepository.save(user);
        return modelMapper.map(user,UserResponseDto.class);
    }
}
