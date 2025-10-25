package com.github.vvpanf.web.flux_security.rest;

import com.github.vvpanf.web.flux_security.dto.AuthRequestDto;
import com.github.vvpanf.web.flux_security.dto.AuthResponseDto;
import com.github.vvpanf.web.flux_security.dto.UserDto;
import com.github.vvpanf.web.flux_security.entity.UserEntity;
import com.github.vvpanf.web.flux_security.mapper.UserMapper;
import com.github.vvpanf.web.flux_security.repo.UserRepo;
import com.github.vvpanf.web.flux_security.security.CustomPrincipal;
import com.github.vvpanf.web.flux_security.security.SecurityService;
import com.github.vvpanf.web.flux_security.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthRestControllerV1 {
    private final SecurityService securityService;
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/register")
    public Mono<UserDto> register(@RequestBody UserDto dto) {
        UserEntity entity = userMapper.map(dto);
        return userService.registerUser(entity)
                .map(userMapper::map);
    }

    @PostMapping("/login")
    public Mono<AuthResponseDto> login(@RequestBody AuthRequestDto authRequestDto) {
        return securityService.authenticate(authRequestDto.getUsername(), authRequestDto.getPassword())
                .flatMap(tokenDetails -> Mono.just(
                        AuthResponseDto.builder()
                                .userId(tokenDetails.getUserId())
                                .token(tokenDetails.getToken())
                                .issuedAt(tokenDetails.getIssuedAt())
                                .expiresAt(tokenDetails.getExpiresAt())
                                .build()
                ));
    }

    @GetMapping("/info")
    public Mono<UserDto> getUserInfo(Authentication authentication) {
        CustomPrincipal customPrincipal = (CustomPrincipal) authentication.getPrincipal();
        return userService.getUserById(customPrincipal.getId())
                .map(userMapper::map);
    }
}
