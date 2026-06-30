package com.restaurant.auth.controller;
import com.restaurant.auth.dto.AuthDtos.*;
import com.restaurant.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") @RequiredArgsConstructor
public class AuthController {
    private final AuthService service;
    @PostMapping("/login") AuthResponse login(@Valid @RequestBody LoginRequest r){return service.login(r);}
    @PostMapping("/register") ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest r){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.register(r));}
    @PostMapping("/logout") ResponseEntity<Void> logout(){return ResponseEntity.noContent().build();}
    @GetMapping("/me") UserView me(Authentication auth){return service.me(auth.getName());}
}
