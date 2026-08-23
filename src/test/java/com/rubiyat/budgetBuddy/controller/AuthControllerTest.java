package com.rubiyat.budgetBuddy.controller;

import com.rubiyat.budgetBuddy.common.exception.UnauthorizedException;
import com.rubiyat.budgetBuddy.dto.request.LoginRequest;
import com.rubiyat.budgetBuddy.dto.request.RegisterRequest;
import com.rubiyat.budgetBuddy.dto.response.AuthResponse;
import com.rubiyat.budgetBuddy.dto.response.UserResponse;
import com.rubiyat.budgetBuddy.factory.TestDataFactory;
import com.rubiyat.budgetBuddy.service.AuthService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest extends BaseControllerTest {

    @MockBean
    private AuthService authService;

    @Nested
    @DisplayName("POST /api/v1/auth/register")
    class RegisterTests {

        @Test
        @DisplayName("Should successfully register user and return 201 Created with JWT token")
        void register_WithValidData_Returns201CreatedAndToken() throws Exception {
            RegisterRequest request = RegisterRequest.builder()
                    .email("new.user@example.com")
                    .password("securePassword123")
                    .firstName("Jane")
                    .lastName("Doe")
                    .build();

            UserResponse userResponse = TestDataFactory.createUserResponse(1L, "new.user@example.com");

            AuthResponse authResponse = AuthResponse.builder()
                    .accessToken("mock_jwt_token_xyz")
                    .tokenType("Bearer")
                    .user(userResponse)
                    .build();

            given(authService.register(any(RegisterRequest.class))).willReturn(authResponse);

            mockMvc.perform(post("/api/v1/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isCreated())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("User registered successfully"))
                    .andExpect(jsonPath("$.data.accessToken").value("mock_jwt_token_xyz"))
                    .andExpect(jsonPath("$.data.tokenType").value("Bearer"))
                    .andExpect(jsonPath("$.data.user.email").value("new.user@example.com"));
        }

        @Test
        @DisplayName("Should return 400 Bad Request when registering with invalid email format")
        void register_WithInvalidEmail_Returns400BadRequest() throws Exception {
            RegisterRequest request = RegisterRequest.builder()
                    .email("invalid-email-format")
                    .password("securePassword123")
                    .firstName("Jane")
                    .lastName("Doe")
                    .build();

            mockMvc.perform(post("/api/v1/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }

        @Test
        @DisplayName("Should return 400 Bad Request when password is shorter than 6 characters")
        void register_WithShortPassword_Returns400BadRequest() throws Exception {
            RegisterRequest request = RegisterRequest.builder()
                    .email("valid@example.com")
                    .password("12345")
                    .firstName("Jane")
                    .lastName("Doe")
                    .build();

            mockMvc.perform(post("/api/v1/auth/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isBadRequest());
        }
    }

    @Nested
    @DisplayName("POST /api/v1/auth/login")
    class LoginTests {

        @Test
        @DisplayName("Should successfully authenticate user and return 200 OK with token")
        void login_WithValidCredentials_Returns200OkAndToken() throws Exception {
            LoginRequest request = LoginRequest.builder()
                    .email("user@example.com")
                    .password("password123")
                    .build();

            UserResponse userResponse = TestDataFactory.createUserResponse(1L, "user@example.com");

            AuthResponse authResponse = AuthResponse.builder()
                    .accessToken("mock_jwt_token_abc")
                    .tokenType("Bearer")
                    .user(userResponse)
                    .build();

            given(authService.login(any(LoginRequest.class))).willReturn(authResponse);

            mockMvc.perform(post("/api/v1/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.message").value("Login successful"))
                    .andExpect(jsonPath("$.data.accessToken").value("mock_jwt_token_abc"))
                    .andExpect(jsonPath("$.data.user.email").value("user@example.com"));
        }

        @Test
        @DisplayName("Should return 401 Unauthorized when user credentials are invalid")
        void login_WithInvalidCredentials_Returns401Unauthorized() throws Exception {
            LoginRequest request = LoginRequest.builder()
                    .email("wrong@example.com")
                    .password("wrongpassword")
                    .build();

            given(authService.login(any(LoginRequest.class)))
                    .willThrow(new UnauthorizedException("Invalid email or password"));

            mockMvc.perform(post("/api/v1/auth/login")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(objectMapper.writeValueAsString(request)))
                    .andExpect(status().isUnauthorized());
        }
    }

    @Nested
    @DisplayName("GET /api/v1/auth/me")
    class GetCurrentUserTests {

        @Test
        @DisplayName("Should return current user profile details when authenticated")
        void getCurrentUser_WhenAuthenticated_ReturnsProfile() throws Exception {
            UserResponse userResponse = TestDataFactory.createUserResponse(1L, "user@example.com");

            given(authService.getCurrentUser(1L)).willReturn(userResponse);

            mockMvc.perform(get("/api/v1/auth/me"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.success").value(true))
                    .andExpect(jsonPath("$.data.id").value(1))
                    .andExpect(jsonPath("$.data.email").value("user@example.com"));
        }
    }
}
