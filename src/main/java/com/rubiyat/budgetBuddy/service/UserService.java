package com.rubiyat.budgetBuddy.service;

import com.rubiyat.budgetBuddy.dto.response.UserResponse;
import com.rubiyat.budgetBuddy.entity.User;

public interface UserService {

    UserResponse getUserProfile(Long userId);

    User getUserById(Long userId);

    User getUserByEmail(String email);
}
