package com.rubiyat.budgetBuddy.dto.response;

import com.rubiyat.budgetBuddy.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}
