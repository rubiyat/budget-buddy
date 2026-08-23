package com.rubiyat.budgetBuddy.service.impl;

import com.rubiyat.budgetBuddy.common.exception.BadRequestException;
import com.rubiyat.budgetBuddy.config.JwtProperties;
import com.rubiyat.budgetBuddy.dto.request.LoginRequest;
import com.rubiyat.budgetBuddy.dto.request.RegisterRequest;
import com.rubiyat.budgetBuddy.dto.response.AuthResponse;
import com.rubiyat.budgetBuddy.dto.response.UserResponse;
import com.rubiyat.budgetBuddy.entity.User;
import com.rubiyat.budgetBuddy.entity.enums.Role;
import com.rubiyat.budgetBuddy.mapper.UserMapper;
import com.rubiyat.budgetBuddy.repository.UserRepository;
import com.rubiyat.budgetBuddy.security.JwtTokenProvider;
import com.rubiyat.budgetBuddy.service.AuthService;
import com.rubiyat.budgetBuddy.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final JwtProperties jwtProperties;
    private final UserMapper userMapper;
    private final UserService userService;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already registered: " + request.getEmail());
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.ROLE_USER);
        user.setActive(true);

        User savedUser = userRepository.save(user);
        log.info("Successfully registered new user with ID: {}", savedUser.getId());

        String jwt = tokenProvider.generateTokenFromUser(
                savedUser.getId(),
                savedUser.getEmail(),
                savedUser.getRole().name()
        );

        return AuthResponse.builder()
                .accessToken(jwt)
                .tokenType("Bearer")
                .expiresInMs(jwtProperties.getExpirationMs())
                .user(userMapper.toResponse(savedUser))
                .build();
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user = userService.getUserByEmail(request.getEmail());

        return AuthResponse.builder()
                .accessToken(jwt)
                .tokenType("Bearer")
                .expiresInMs(jwtProperties.getExpirationMs())
                .user(userMapper.toResponse(user))
                .build();
    }

    @Override
    public UserResponse getCurrentUser(Long userId) {
        return userService.getUserProfile(userId);
    }
}
