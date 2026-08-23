package com.rubiyat.budgetBuddy.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rubiyat.budgetBuddy.security.CustomUserDetailsService;
import com.rubiyat.budgetBuddy.security.JwtAuthenticationEntryPoint;
import com.rubiyat.budgetBuddy.security.JwtTokenProvider;
import com.rubiyat.budgetBuddy.security.UserPrincipal;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

@AutoConfigureMockMvc(addFilters = false)
public abstract class BaseControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @MockBean
    protected JwtTokenProvider jwtTokenProvider;

    @MockBean
    protected CustomUserDetailsService customUserDetailsService;

    @MockBean
    protected JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    protected UserPrincipal testUserPrincipal;

    @BeforeEach
    protected void setUpBaseSecurityContext() {
        testUserPrincipal = UserPrincipal.builder()
                .id(1L)
                .email("user@example.com")
                .password("password")
                .firstName("John")
                .lastName("Doe")
                .active(true)
                .authorities(Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER")))
                .build();

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(testUserPrincipal, null, testUserPrincipal.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }
}
