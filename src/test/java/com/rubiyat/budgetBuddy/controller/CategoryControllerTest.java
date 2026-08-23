package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.dto.request.CategoryRequest;
import com.rubiyat.budgetBuddy.dto.response.CategoryResponse;
import com.rubiyat.budgetBuddy.entity.enums.CategoryType;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.CategoryService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.doNothing;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CategoryController.class)
@AutoConfigureMockMvc(addFilters = false)
class CategoryControllerTest extends BaseControllerTest {

    @MockBean
    private CategoryService categoryService;

    @Nested
    @DisplayName("POST /api/v1/categories")
    class CreateCategoryTests {

        @Test
        @DisplayName("Should create custom category and return 201 Created")
        void createCategory_WithValidData_Returns201Created() throws Exception {
            CategoryRequest request = TestDataFactory.createCategoryRequest("Groceries", CategoryType.EXPENSE);
            CategoryResponse response = TestDataFactory.createCategoryResponse(5L, "Groceries", CategoryType.EXPENSE, false);

            given(categoryService.createCategory(eq(1L), any(CategoryRequest.class))).willReturn(response);

            mockMvc.perform(post("/api/v1/categories")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Category created successfully"))
                    .andExpect(jsonPath("$.data.id").value(5))
                    .andExpect(jsonPath("$.data.name").value("Groceries"))
                    .andExpect(jsonPath("$.data.type").value("EXPENSE"));
        }

        @Test
        @DisplayName("Should return 400 Bad Request when category name is missing")
        void createCategory_WithMissingName_Returns400BadRequest() throws Exception {
            CategoryRequest request = CategoryRequest.builder()
                    .type(CategoryType.EXPENSE)
                    .icon("shopping-cart")
                    .build();

            mockMvc.perform(post("/api/v1/categories")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/categories")
    class GetCategoriesTests {

        @Test
        @DisplayName("Should return all available categories for user")
        void getCategories_ReturnsAllCategories() throws Exception {
            CategoryResponse cat1 = TestDataFactory.createCategoryResponse(1L, "Salary", CategoryType.INCOME, true);
            CategoryResponse cat2 = TestDataFactory.createCategoryResponse(2L, "Groceries", CategoryType.EXPENSE, false);

            given(categoryService.getAvailableCategories(1L)).willReturn(List.of(cat1, cat2));

            mockMvc.perform(get("/api/v1/categories"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.length()").value(2))
                    .andExpect(jsonPath("$.data[0].name").value("Salary"))
                    .andExpect(jsonPath("$.data[1].name").value("Groceries"));
        }

        @Test
        @DisplayName("Should return filtered categories when type parameter is provided")
        void getCategories_FilteredByType_ReturnsMatchingCategories() throws Exception {
            CategoryResponse cat = TestDataFactory.createCategoryResponse(1L, "Salary", CategoryType.INCOME, true);

            given(categoryService.getAvailableCategoriesByType(1L, CategoryType.INCOME)).willReturn(List.of(cat));

            mockMvc.perform(get("/api/v1/categories").param("type", "INCOME"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.length()").value(1))
                    .andExpect(jsonPath("$.data[0].type").value("INCOME"));
        }

        @Test
        @DisplayName("Should return category details by ID")
        void getCategoryById_WhenExists_ReturnsCategory() throws Exception {
            CategoryResponse cat = TestDataFactory.createCategoryResponse(1L, "Salary", CategoryType.INCOME, true);

            given(categoryService.getCategoryById(1L, 1L)).willReturn(cat);

            mockMvc.perform(get("/api/v1/categories/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(1))
                    .andExpect(jsonPath("$.data.name").value("Salary"));
        }
    }

    @Nested
    @DisplayName("PUT & DELETE /api/v1/categories/{id}")
    class UpdateAndDeleteCategoryTests {

        @Test
        @DisplayName("Should update custom category details")
        void updateCategory_WithValidData_ReturnsUpdatedCategory() throws Exception {
            CategoryRequest request = TestDataFactory.createCategoryRequest("Organic Groceries", CategoryType.EXPENSE);
            CategoryResponse response = TestDataFactory.createCategoryResponse(2L, "Organic Groceries", CategoryType.EXPENSE, false);

            given(categoryService.updateCategory(eq(1L), eq(2L), any(CategoryRequest.class))).willReturn(response);

            mockMvc.perform(put("/api/v1/categories/2")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Category updated successfully"))
                    .andExpect(jsonPath("$.data.name").value("Organic Groceries"));
        }

        @Test
        @DisplayName("Should delete custom category by ID")
        void deleteCategory_WhenExists_Returns200Ok() throws Exception {
            doNothing().when(categoryService).deleteCategory(1L, 2L);

            mockMvc.perform(delete("/api/v1/categories/2"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Category deleted successfully"));
        }
    }
}
