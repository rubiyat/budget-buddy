package com.rubiyat.budgetBuddy.dto.response;

import com.rubiyat.budgetBuddy.entity.enums.CategoryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryResponse {

    private Long id;
    private Long userId;
    private String name;
    private CategoryType type;
    private String icon;
    private String color;
    private boolean isDefault;
    private Instant createdAt;
    private Instant updatedAt;
}
