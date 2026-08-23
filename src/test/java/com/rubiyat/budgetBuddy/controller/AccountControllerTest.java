package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.common.exception.ResourceNotFoundException;
import com.rubiyat.budgetBuddy.dto.request.AccountRequest;
import com.rubiyat.budgetBuddy.dto.response.AccountResponse;
import com.rubiyat.budgetBuddy.entity.enums.AccountType;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.AccountService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.doNothing;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AccountController.class)
@AutoConfigureMockMvc(addFilters = false)
class AccountControllerTest extends BaseControllerTest {

    @MockBean
    private AccountService accountService;

    @Nested
    @DisplayName("POST /api/v1/accounts")
    class CreateAccountTests {

        @Test
        @DisplayName("Should create a financial account and return 201 Created")
        void createAccount_WithValidData_Returns201Created() throws Exception {
            AccountRequest request = TestDataFactory.createAccountRequest(
                    "Primary Checking Account", AccountType.CHECKING, new BigDecimal("1500.00")
            );

            AccountResponse response = TestDataFactory.createAccountResponse(
                    10L, "Primary Checking Account", AccountType.CHECKING, new BigDecimal("1500.00")
            );

            given(accountService.createAccount(eq(1L), any(AccountRequest.class))).willReturn(response);

            mockMvc.perform(post("/api/v1/accounts")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Account created successfully"))
                    .andExpect(jsonPath("$.data.id").value(10))
                    .andExpect(jsonPath("$.data.name").value("Primary Checking Account"))
                    .andExpect(jsonPath("$.data.balance").value(1500.00));
        }

        @Test
        @DisplayName("Should return 400 Bad Request when creating account with negative balance")
        void createAccount_WithNegativeBalance_Returns400BadRequest() throws Exception {
            AccountRequest request = TestDataFactory.createAccountRequest(
                    "Invalid Account", AccountType.SAVINGS, new BigDecimal("-100.00")
            );

            mockMvc.perform(post("/api/v1/accounts")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Should return 400 Bad Request when account name is missing")
        void createAccount_WithMissingName_Returns400BadRequest() throws Exception {
            AccountRequest request = AccountRequest.builder()
                    .type(AccountType.CHECKING)
                    .balance(new BigDecimal("500.00"))
                    .currency("USD")
                    .build();

            mockMvc.perform(post("/api/v1/accounts")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/accounts")
    class GetAccountsTests {

        @Test
        @DisplayName("Should return list of active accounts for current user")
        void getUserAccounts_WhenAuthenticated_ReturnsAccountList() throws Exception {
            AccountResponse acc1 = TestDataFactory.createAccountResponse(1L, "Checking", AccountType.CHECKING, new BigDecimal("2500.50"));
            AccountResponse acc2 = TestDataFactory.createAccountResponse(2L, "Emergency Savings", AccountType.SAVINGS, new BigDecimal("10000.00"));

            given(accountService.getUserAccounts(1L)).willReturn(List.of(acc1, acc2));

            mockMvc.perform(get("/api/v1/accounts"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.length()").value(2))
                    .andExpect(jsonPath("$.data[0].name").value("Checking"))
                    .andExpect(jsonPath("$.data[1].name").value("Emergency Savings"));
        }

        @Test
        @DisplayName("Should return single account details by ID")
        void getAccountById_WhenExists_ReturnsAccount() throws Exception {
            AccountResponse response = TestDataFactory.createAccountResponse(1L, "Checking", AccountType.CHECKING, new BigDecimal("2500.50"));

            given(accountService.getAccountById(1L, 1L)).willReturn(response);

            mockMvc.perform(get("/api/v1/accounts/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(1))
                    .andExpect(jsonPath("$.data.name").value("Checking"));
        }

        @Test
        @DisplayName("Should return 404 Not Found when account ID does not exist")
        void getAccountById_WhenNotFound_Returns404NotFound() throws Exception {
            given(accountService.getAccountById(1L, 999L))
                    .willThrow(new ResourceNotFoundException("Account not found with id: 999"));

            mockMvc.perform(get("/api/v1/accounts/999"))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("PUT & DELETE /api/v1/accounts/{id}")
    class UpdateAndDeleteAccountTests {

        @Test
        @DisplayName("Should update existing account and return updated details")
        void updateAccount_WithValidData_ReturnsUpdatedAccount() throws Exception {
            AccountRequest request = TestDataFactory.createAccountRequest("Updated Savings", AccountType.SAVINGS, new BigDecimal("3000.00"));
            AccountResponse response = TestDataFactory.createAccountResponse(1L, "Updated Savings", AccountType.SAVINGS, new BigDecimal("3000.00"));

            given(accountService.updateAccount(eq(1L), eq(1L), any(AccountRequest.class))).willReturn(response);

            mockMvc.perform(put("/api/v1/accounts/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Account updated successfully"))
                    .andExpect(jsonPath("$.data.name").value("Updated Savings"));
        }

        @Test
        @DisplayName("Should delete account by ID and return success message")
        void deleteAccount_WhenExists_Returns200Ok() throws Exception {
            doNothing().when(accountService).deleteAccount(1L, 1L);

            mockMvc.perform(delete("/api/v1/accounts/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Account deleted successfully"));
        }
    }
}
