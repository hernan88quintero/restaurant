package com.restaurant.auth.service;
import com.restaurant.auth.domain.User;
import com.restaurant.auth.dto.AuthDtos.*;
import com.restaurant.auth.repository.*;
import com.restaurant.auth.security.JwtService;
import com.restaurant.shared.exception.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.stream.Collectors;
@Service @RequiredArgsConstructor
public class AuthService {
    private final UserRepository users; private final RoleRepository roles; private final PasswordEncoder encoder;
    private final AuthenticationManager authentication; private final JwtService jwt;
    @Transactional public AuthResponse login(LoginRequest r){
        try{authentication.authenticate(new UsernamePasswordAuthenticationToken(r.email(),r.password()));}
        catch(AuthenticationException e){throw new ApiException(HttpStatus.UNAUTHORIZED,"Credenciales inválidas");}
        var user=users.findByEmailIgnoreCaseAndDeletedFalse(r.email()).orElseThrow();
        user.setLastLoginAt(Instant.now()); return response(user);
    }
    @Transactional public AuthResponse register(RegisterRequest r){
        if(users.existsByEmailIgnoreCase(r.email()))throw ApiException.conflict("El email ya está registrado");
        var role=roles.findByName("ROLE_WAITER").orElseThrow();
        var u=new User();u.setFullName(r.fullName());u.setEmail(r.email().toLowerCase());u.setPasswordHash(encoder.encode(r.password()));
        u.getRoles().add(role);users.save(u);return response(u);
    }
    @Transactional(readOnly=true) public UserView me(String email){return view(users.findByEmailIgnoreCaseAndDeletedFalse(email).orElseThrow());}
    private AuthResponse response(User u){return new AuthResponse(jwt.generate(u),"Bearer",jwt.expiration(),view(u));}
    private UserView view(User u){return new UserView(u.getId(),u.getFullName(),u.getEmail(),
        u.getRoles().stream().map(x->x.getName()).collect(Collectors.toSet()),
        u.getRoles().stream().flatMap(x->x.getPermissions().stream()).map(x->x.getCode()).collect(Collectors.toSet()));}
}
