package com.rubiyat.budgetBuddy.mapper;

import com.rubiyat.budgetBuddy.dto.request.CategoryRequest;
import com.rubiyat.budgetBuddy.dto.response.CategoryResponse;
import com.rubiyat.budgetBuddy.entity.Category;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true), unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

    @Mapping(target = "userId", source = "user.id")
    CategoryResponse toResponse(Category category);

    List<CategoryResponse> toResponseList(List<Category> categories);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "default", constant = "false")
    @Mapping(target = "transactions", ignore = true)
    @Mapping(target = "budgets", ignore = true)
    Category toEntity(CategoryRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "default", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    @Mapping(target = "budgets", ignore = true)
    void updateEntityFromRequest(CategoryRequest request, @MappingTarget Category category);
}
