package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.dto.response.UserResponse;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@AutoConfigureMockMvc(addFilters = false)
class UserControllerTest extends BaseControllerTest {

    @MockBean
    private UserService userService;

    @Nested
    @DisplayName("GET /api/v1/users/profile")
    class GetProfileTests {

        @Test
        @DisplayName("Should return authenticated user profile")
        void getProfile_WhenAuthenticated_ReturnsUserProfile() throws Exception {
            UserResponse response = TestDataFactory.createUserResponse(1L, "user@example.com");

            given(userService.getUserProfile(1L)).willReturn(response);

            mockMvc.perform(get("/api/v1/users/profile"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(1))
                    .andExpect(jsonPath("$.data.email").value("user@example.com"))
                    .andExpect(jsonPath("$.data.firstName").value("John"));
        }
    }

    @Nested
    @DisplayName("GET /api/v1/users/{id}")
    class GetUserByIdTests {

        @Test
        @DisplayName("Should return user profile details by ID")
        void getUserById_WhenCalled_ReturnsUserProfile() throws Exception {
            UserResponse response = TestDataFactory.createUserResponse(2L, "target.user@example.com");

            given(userService.getUserProfile(2L)).willReturn(response);

            mockMvc.perform(get("/api/v1/users/2"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(2))
                    .andExpect(jsonPath("$.data.email").value("target.user@example.com"));
        }
    }
}
