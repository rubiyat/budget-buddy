package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.request.LoginRequest;
import com.rubiyat.budgetBuddy.dto.request.RegisterRequest;
import com.rubiyat.budgetBuddy.dto.response.AuthResponse;
import com.rubiyat.budgetBuddy.dto.response.UserResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);

    UserResponse getCurrentUser(Long userId);
}
