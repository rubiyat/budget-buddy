package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.dto.request.TransactionRequest;
import com.rubiyat.budgetBuddy.dto.response.TransactionResponse;
import com.rubiyat.budgetBuddy.entity.enums.TransactionType;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.TransactionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.doNothing;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionController.class)
@AutoConfigureMockMvc(addFilters = false)
class TransactionControllerTest extends BaseControllerTest {

    @MockBean
    private TransactionService transactionService;

    @Nested
    @DisplayName("POST /api/v1/transactions")
    class CreateTransactionTests {

        @Test
        @DisplayName("Should record a transaction and return 201 Created")
        void createTransaction_WithValidData_Returns201Created() throws Exception {
            TransactionRequest request = TestDataFactory.createTransactionRequest(1L, 2L, new BigDecimal("75.50"), TransactionType.EXPENSE, "Weekly Grocery Shopping");
            TransactionResponse response = TestDataFactory.createTransactionResponse(100L, 1L, 2L, new BigDecimal("75.50"), TransactionType.EXPENSE, "Weekly Grocery Shopping");

            given(transactionService.createTransaction(eq(1L), any(TransactionRequest.class))).willReturn(response);

            mockMvc.perform(post("/api/v1/transactions")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Transaction recorded successfully"))
                    .andExpect(jsonPath("$.data.id").value(100))
                    .andExpect(jsonPath("$.data.description").value("Weekly Grocery Shopping"))
                    .andExpect(jsonPath("$.data.amount").value(75.50));
        }

        @Test
        @DisplayName("Should return 400 Bad Request when transaction amount is less than 0.01")
        void createTransaction_WithInvalidAmount_Returns400BadRequest() throws Exception {
            TransactionRequest request = TransactionRequest.builder()
                    .accountId(1L)
                    .amount(new BigDecimal("0.00"))
                    .type(TransactionType.EXPENSE)
                    .description("Invalid Zero Amount")
                    .build();

            mockMvc.perform(post("/api/v1/transactions")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Should return 400 Bad Request when account ID is null")
        void createTransaction_WithMissingAccountId_Returns400BadRequest() throws Exception {
            TransactionRequest request = TransactionRequest.builder()
                    .amount(new BigDecimal("50.00"))
                    .type(TransactionType.EXPENSE)
                    .description("Missing Account ID")
                    .build();

            mockMvc.perform(post("/api/v1/transactions")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/transactions")
    class GetTransactionsTests {

        @Test
        @DisplayName("Should return paginated list of transactions for current user")
        void getTransactions_ReturnsPaginatedTransactions() throws Exception {
            TransactionResponse t1 = TestDataFactory.createTransactionResponse(100L, 1L, 2L, new BigDecimal("120.00"), TransactionType.EXPENSE, "Dinner with team");

            Page<TransactionResponse> pageResponse = new PageImpl<>(List.of(t1), PageRequest.of(0, 20), 1);

            given(transactionService.getUserTransactions(eq(1L), any(Pageable.class))).willReturn(pageResponse);

            mockMvc.perform(get("/api/v1/transactions"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.content[0].description").value("Dinner with team"))
                    .andExpect(jsonPath("$.data.totalElements").value(1));
        }

        @Test
        @DisplayName("Should return transactions within date range")
        void getTransactionsByDateRange_ReturnsMatchingTransactions() throws Exception {
            Instant start = Instant.parse("2026-08-01T00:00:00Z");
            Instant end = Instant.parse("2026-08-31T23:59:59Z");

            TransactionResponse t1 = TestDataFactory.createTransactionResponse(101L, 1L, 1L, new BigDecimal("3000.00"), TransactionType.INCOME, "Monthly Salary");

            given(transactionService.getTransactionsByDateRange(1L, start, end)).willReturn(List.of(t1));

            mockMvc.perform(get("/api/v1/transactions/range")
                            .param("startDate", "2026-08-01T00:00:00Z")
                            .param("endDate", "2026-08-31T23:59:59Z"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data[0].description").value("Monthly Salary"));
        }

        @Test
        @DisplayName("Should return single transaction details by ID")
        void getTransactionById_WhenExists_ReturnsTransaction() throws Exception {
            TransactionResponse response = TestDataFactory.createTransactionResponse(100L, 1L, 2L, new BigDecimal("75.50"), TransactionType.EXPENSE, "Grocery Shopping");

            given(transactionService.getTransactionById(1L, 100L)).willReturn(response);

            mockMvc.perform(get("/api/v1/transactions/100"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(100))
                    .andExpect(jsonPath("$.data.description").value("Grocery Shopping"));
        }
    }

    @Nested
    @DisplayName("PUT & DELETE /api/v1/transactions/{id}")
    class UpdateAndDeleteTransactionTests {

        @Test
        @DisplayName("Should update transaction and return updated details")
        void updateTransaction_WithValidData_ReturnsUpdatedTransaction() throws Exception {
            TransactionRequest request = TestDataFactory.createTransactionRequest(1L, 2L, new BigDecimal("85.00"), TransactionType.EXPENSE, "Updated Grocery Shopping");
            TransactionResponse response = TestDataFactory.createTransactionResponse(100L, 1L, 2L, new BigDecimal("85.00"), TransactionType.EXPENSE, "Updated Grocery Shopping");

            given(transactionService.updateTransaction(eq(1L), eq(100L), any(TransactionRequest.class))).willReturn(response);

            mockMvc.perform(put("/api/v1/transactions/100")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Transaction updated successfully"))
                    .andExpect(jsonPath("$.data.amount").value(85.00));
        }

        @Test
        @DisplayName("Should delete transaction by ID and return success response")
        void deleteTransaction_WhenExists_Returns200Ok() throws Exception {
            doNothing().when(transactionService).deleteTransaction(1L, 100L);

            mockMvc.perform(delete("/api/v1/transactions/100"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Transaction deleted successfully"));
        }
    }
}
