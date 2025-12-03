package com.userservice.UserService.security;

import com.userservice.UserService.dto.LoginResponseDto;
import com.userservice.UserService.entity.OAuth2ProviderType;
import com.userservice.UserService.entity.Role;
import com.userservice.UserService.entity.User;
import com.userservice.UserService.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OAuth2AuthenticationService {

    private final AuthenticationUtil authenticationUtil;
    private final UserRepository userRepository;

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId){

        OAuth2ProviderType providerType = authenticationUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId = oAuth2User.getAttribute("sub"); //only for google
        if(providerId == null)
            throw new IllegalArgumentException("Auth type not supported");
        String username = oAuth2User.getAttribute("name");
        String email = oAuth2User.getAttribute("email");

        User user = userRepository.findByEmail(email).orElse(null);

        if(user != null){
            if(!user.getOAuth2ProviderType().equals(providerType))
                throw new RuntimeException("User is already registered through a different method");
        }
        else{
            user = User.builder().name(username).email(email)
                    .providerId(providerId)
                    .oAuth2ProviderType(providerType)
                    .active(true)
                    .role(Role.USER).build();
            userRepository.save(user);
        }
        String jwtToken = authenticationUtil.generateJwtToken(user);
        return ResponseEntity.ok().body(new LoginResponseDto(jwtToken, user.getId()));
    }
}
