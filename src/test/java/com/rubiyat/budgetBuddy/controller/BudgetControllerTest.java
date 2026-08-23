package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.dto.request.BudgetRequest;
import com.rubiyat.budgetBuddy.dto.response.BudgetResponse;
import com.rubiyat.budgetBuddy.entity.enums.BudgetPeriod;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.BudgetService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.doNothing;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BudgetController.class)
@AutoConfigureMockMvc(addFilters = false)
class BudgetControllerTest extends BaseControllerTest {

    @MockBean
    private BudgetService budgetService;

    @Nested
    @DisplayName("POST /api/v1/budgets")
    class CreateBudgetTests {

        @Test
        @DisplayName("Should create budget target and return 201 Created")
        void createBudget_WithValidData_Returns201Created() throws Exception {
            BudgetRequest request = TestDataFactory.createBudgetRequest(2L, new BigDecimal("500.00"));
            BudgetResponse response = TestDataFactory.createBudgetResponse(10L, 2L, "Groceries", new BigDecimal("500.00"), new BigDecimal("150.00"));

            given(budgetService.createBudget(eq(1L), any(BudgetRequest.class))).willReturn(response);

            mockMvc.perform(post("/api/v1/budgets")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Budget created successfully"))
                    .andExpect(jsonPath("$.data.id").value(10))
                    .andExpect(jsonPath("$.data.amount").value(500.00))
                    .andExpect(jsonPath("$.data.spentAmount").value(150.00));
        }

        @Test
        @DisplayName("Should return 400 Bad Request when budget amount is zero or negative")
        void createBudget_WithZeroAmount_Returns400BadRequest() throws Exception {
            BudgetRequest request = BudgetRequest.builder()
                    .categoryId(2L)
                    .amount(new BigDecimal("0.00"))
                    .period(BudgetPeriod.MONTHLY)
                    .startDate(LocalDate.of(2026, 8, 1))
                    .endDate(LocalDate.of(2026, 8, 31))
                    .build();

            mockMvc.perform(post("/api/v1/budgets")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/budgets")
    class GetBudgetsTests {

        @Test
        @DisplayName("Should return user budgets with spending calculations")
        void getUserBudgets_WhenAuthenticated_ReturnsBudgetList() throws Exception {
            BudgetResponse b1 = TestDataFactory.createBudgetResponse(1L, 2L, "Groceries", new BigDecimal("600.00"), new BigDecimal("200.00"));

            given(budgetService.getUserBudgets(1L)).willReturn(List.of(b1));

            mockMvc.perform(get("/api/v1/budgets"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.length()").value(1))
                    .andExpect(jsonPath("$.data[0].categoryName").value("Groceries"))
                    .andExpect(jsonPath("$.data[0].remainingAmount").value(400.00));
        }

        @Test
        @DisplayName("Should return budget details by ID")
        void getBudgetById_WhenExists_ReturnsBudget() throws Exception {
            BudgetResponse b1 = TestDataFactory.createBudgetResponse(1L, 2L, "Groceries", new BigDecimal("600.00"), new BigDecimal("200.00"));

            given(budgetService.getBudgetById(1L, 1L)).willReturn(b1);

            mockMvc.perform(get("/api/v1/budgets/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(1))
                    .andExpect(jsonPath("$.data.amount").value(600.00));
        }
    }

    @Nested
    @DisplayName("PUT & DELETE /api/v1/budgets/{id}")
    class UpdateAndDeleteBudgetTests {

        @Test
        @DisplayName("Should update existing budget definition")
        void updateBudget_WithValidData_ReturnsUpdatedBudget() throws Exception {
            BudgetRequest request = TestDataFactory.createBudgetRequest(2L, new BigDecimal("750.00"));
            BudgetResponse response = TestDataFactory.createBudgetResponse(1L, 2L, "Groceries", new BigDecimal("750.00"), new BigDecimal("200.00"));

            given(budgetService.updateBudget(eq(1L), eq(1L), any(BudgetRequest.class))).willReturn(response);

            mockMvc.perform(put("/api/v1/budgets/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Budget updated successfully"))
                    .andExpect(jsonPath("$.data.amount").value(750.00));
        }

        @Test
        @DisplayName("Should delete budget target by ID")
        void deleteBudget_WhenExists_Returns200Ok() throws Exception {
            doNothing().when(budgetService).deleteBudget(1L, 1L);

            mockMvc.perform(delete("/api/v1/budgets/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Budget deleted successfully"));
        }
    }
}
