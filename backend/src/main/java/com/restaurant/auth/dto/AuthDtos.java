package com.restaurant.auth.dto;
import jakarta.validation.constraints.*;
import java.util.Set;
public final class AuthDtos {
    private AuthDtos(){}
    public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
    public record RegisterRequest(@NotBlank @Size(max=120) String fullName,@Email @NotBlank String email,
                                  @NotBlank @Size(min=8,max=72) String password){}
    public record UserView(Long id,String fullName,String email,Set<String> roles,Set<String> permissions){}
    public record AuthResponse(String accessToken,String tokenType,long expiresIn,UserView user){}
}
