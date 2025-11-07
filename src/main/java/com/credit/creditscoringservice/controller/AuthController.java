package com.credit.creditscoringservice.controller;

import com.credit.creditscoringservice.dto.LoginRequest;
import com.credit.creditscoringservice.dto.LoginResponse;
import com.credit.creditscoringservice.security.CustomUserDetailsService;
import com.credit.creditscoringservice.security.JwtTokenProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final CustomUserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenProvider jwtTokenProvider,
                          CustomUserDetailsService userDetailsService,
                          PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userDetailsService = userDetailsService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            // Kullanıcıyı yükle ve şifreyi kontrol et
            var userDetails = userDetailsService.loadUserByUsername(request.getUsername());
            boolean matches = passwordEncoder.matches(request.getPassword(), userDetails.getPassword());
            System.out.println("Password match: " + matches + ", input: " + request.getPassword());

            if (!matches) {
                return ResponseEntity.status(401).body("Invalid username or password");
            }

            // AuthenticationManager üzerinden auth işlemi
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );

            String token = jwtTokenProvider.generateToken(auth.getName());
            return ResponseEntity.ok(new LoginResponse(token, auth.getName()));

        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }
}
