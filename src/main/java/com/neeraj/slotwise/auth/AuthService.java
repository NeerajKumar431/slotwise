package com.neeraj.slotwise.auth;

import com.neeraj.slotwise.common.exception.BadRequestException;
import com.neeraj.slotwise.common.exception.ConflictException;
import com.neeraj.slotwise.common.exception.UnauthorizedException;
import com.neeraj.slotwise.security.TokenService;
import com.neeraj.slotwise.user.Role;
import com.neeraj.slotwise.user.User;
import com.neeraj.slotwise.user.UserRepository;
import com.neeraj.slotwise.user.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    @Transactional
    public AuthResponse register(RegisterRequest request){
        if (request.role()== Role.ADMIN){
            throw new BadRequestException("Admin accounts cannot be self-registered");
        }

        String email=normalize(request.email());
        if (userRepository.existsByEmail(email)){
            throw new ConflictException("Email is already registered");
        }

        User user= User.builder()
                .fullName(request.fullName().trim())
                .email(email)
                .password(passwordEncoder.encode(request.password()))
                .role(request.role())
                .build();

        User saved=userRepository.save(user);
        return AuthResponse.bearer(tokenService.generateToken(saved), UserResponse.from(saved));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request){
        User user=userRepository.findByEmail(normalize(request.email()))
                .filter(found -> passwordEncoder.matches(request.password(), found.getPassword()))
                .orElseThrow(() -> new UnauthorizedException("Invalid email or password"));

        return AuthResponse.bearer(tokenService.generateToken(user), UserResponse.from(user));
    }

    private String normalize(String email){
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
