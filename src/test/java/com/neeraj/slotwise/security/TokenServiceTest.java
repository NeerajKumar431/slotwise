package com.neeraj.slotwise.security;

import com.neeraj.slotwise.user.Role;
import com.neeraj.slotwise.user.User;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;

import javax.crypto.SecretKey;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;

class TokenServiceTest {

    private static final String SECRET="test-secret-test-secret-test-secret-1234";

    @Test
    void generatedTokenCanBeDecodedAndCarriesTheUserClaims(){
        JwtProperties properties=new JwtProperties(SECRET, 60);
        JwtConfig config=new JwtConfig();
        SecretKey key=config.jwtSecretKey(properties);

        TokenService tokenService=new TokenService(config.jwtEncoder(key), properties);
        JwtDecoder decoder=config.jwtDecoder(key);

        User user=User.builder()
                .id(7L)
                .fullName("Test Provider")
                .email("provider@test.com")
                .role(Role.PROVIDER)
                .build();

        String token= tokenService.generateToken(user);
        Jwt jwt=decoder.decode(token);

        assertThat(jwt.getSubject()).isEqualTo("7");
        assertThat(jwt.getClaimAsString("role")).isEqualTo("PROVIDER");
        assertThat(jwt.getClaimAsString("email")).isEqualTo("provider@test.com");
        assertThat(jwt.getExpiresAt()).isAfter(Instant.now());
    }
}
