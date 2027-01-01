package com.neeraj.slotwise.auth;

import com.neeraj.slotwise.user.UserResponse;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UserResponse user
) {
    public static AuthResponse bearer(String accessToken, UserResponse user){
        return new AuthResponse(accessToken, "Bearer", user);
    }
}
