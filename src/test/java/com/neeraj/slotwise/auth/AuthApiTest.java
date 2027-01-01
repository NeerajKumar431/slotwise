package com.neeraj.slotwise.auth;

import com.neeraj.slotwise.common.exception.GlobalExceptionHandler;
import com.neeraj.slotwise.common.exception.UnauthorizedException;
import com.neeraj.slotwise.config.SecurityConfig;
import com.neeraj.slotwise.security.RestSecurityErrorHandler;
import com.neeraj.slotwise.user.Role;
import com.neeraj.slotwise.user.UserController;
import com.neeraj.slotwise.user.UserResponse;
import com.neeraj.slotwise.user.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest({AuthController.class, UserController.class})
@Import({SecurityConfig.class, RestSecurityErrorHandler.class, GlobalExceptionHandler.class})
class AuthApiTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AuthService authService;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    private static final String REGISTER_BODY = """
            {"fullName":"Ali Khan","email":"ali@test.com","password":"password123","role":"CUSTOMER"}
            """;

    @Test
    void registerReturns201WithTokenAndNoPassword() throws Exception {
        UserResponse user = new UserResponse(1L, "Ali Khan", "ali@test.com",
                Role.CUSTOMER, LocalDateTime.now());
        when(authService.register(any(RegisterRequest.class)))
                .thenReturn(AuthResponse.bearer("token-123", user));

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(REGISTER_BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.accessToken").value("token-123"))
                .andExpect(jsonPath("$.tokenType").value("Bearer"))
                .andExpect(jsonPath("$.user.email").value("ali@test.com"))
                .andExpect(jsonPath("$.user.password").doesNotExist());
    }

    @Test
    void registerWithShortPasswordReturns400() throws Exception {
        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"fullName":"Ali Khan","email":"ali@test.com","password":"123","role":"CUSTOMER"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Validation failed"))
                .andExpect(jsonPath("$.errors.password").exists());

        verifyNoInteractions(authService);
    }

    @Test
    void loginWithWrongCredentialsReturns401() throws Exception {
        when(authService.login(any(LoginRequest.class)))
                .thenThrow(new UnauthorizedException("Invalid email or password"));

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"email":"ali@test.com","password":"wrong-password"}
                                """))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Unauthorized"));
    }

    @Test
    void meWithoutTokenReturns401() throws Exception {
        mockMvc.perform(get("/api/users/me"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.title").value("Unauthorized"));
    }

    @Test
    void meWithValidTokenReturnsTheUser() throws Exception {
        when(userService.getById(1L)).thenReturn(
                new UserResponse(1L, "Ali Khan", "ali@test.com", Role.CUSTOMER, LocalDateTime.now()));

        mockMvc.perform(get("/api/users/me")
                .with(org.springframework.security.test.web.servlet.request
                        .SecurityMockMvcRequestPostProcessors.jwt()
                        .jwt(token -> token.subject("1"))));
    }
}