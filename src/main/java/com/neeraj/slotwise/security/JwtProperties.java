package com.neeraj.slotwise.security;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(

        @NotBlank(message = "app.jwt.secret must be set")
        @Size(min = 32, message = "app.jwt.secret must be at least 32 characters")
        String secret,

        @Min(1)
        long expirationMinutes
) {
}
